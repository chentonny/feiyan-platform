package com.pkb.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class WechatServiceImpl implements com.pkb.service.WechatService {
    
    @Value("${wechat.open.appid:}")
    private String openAppId;
    
    @Value("${wechat.open.appsecret:}")
    private String openAppSecret;
    
    @Value("${wechat.open.redirect-uri:}")
    private String redirectUri;
    
    private final StringRedisTemplate redisTemplate;
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    
    private static final String TICKET_PREFIX = "wechat:ticket:";
    private static final long TICKET_EXPIRE_MINUTES = 5;
    
    public WechatServiceImpl(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }
    
    @Override
    public String getQrCodeUrl() {
        String ticket = UUID.randomUUID().toString().replace("-", "");
        
        redisTemplate.opsForValue().set(
            TICKET_PREFIX + ticket, 
            "pending", 
            TICKET_EXPIRE_MINUTES, 
            TimeUnit.MINUTES
        );
        
        String state = ticket;
        String url = String.format(
            "https://open.weixin.qq.com/connect/qrconnect?appid=%s&redirect_uri=%s&response_type=code&scope=snsapi_login&state=%s#wechat_redirect",
            openAppId,
            redirectUri,
            state
        );
        
        return url;
    }
    
    @Override
    public Map<String, Object> checkScanStatus(String ticket) {
        Map<String, Object> result = new HashMap<>();
        String key = TICKET_PREFIX + ticket;
        String status = redisTemplate.opsForValue().get(key);
        
        if (status == null) {
            result.put("status", "expired");
            result.put("message", "二维码已过期");
        } else if ("pending".equals(status)) {
            result.put("status", "waiting");
            result.put("message", "等待扫码");
        } else if (status.startsWith("scanned:")) {
            String openId = status.substring(8);
            result.put("status", "success");
            result.put("openId", openId);
            redisTemplate.delete(key);
        }
        
        return result;
    }
    
    @Override
    public Map<String, Object> getUserInfo(String code) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            String tokenUrl = String.format(
                "https://api.weixin.qq.com/sns/oauth2/access_token?appid=%s&secret=%s&code=%s&grant_type=authorization_code",
                openAppId, openAppSecret, code
            );
            
            String tokenResponse = restTemplate.getForObject(tokenUrl, String.class);
            Map<String, Object> tokenMap = objectMapper.readValue(tokenResponse, Map.class);
            
            if (tokenMap.containsKey("access_token")) {
                String accessToken = (String) tokenMap.get("access_token");
                String openId = (String) tokenMap.get("openid");
                
                String userUrl = String.format(
                    "https://api.weixin.qq.com/sns/userinfo?access_token=%s&openid=%s",
                    accessToken, openId
                );
                
                String userResponse = restTemplate.getForObject(userUrl, String.class);
                Map<String, Object> userMap = objectMapper.readValue(userResponse, Map.class);
                
                result.put("openId", openId);
                result.put("nickname", userMap.get("nickname"));
                result.put("headimgurl", userMap.get("headimgurl"));
                result.put("success", true);
            } else {
                result.put("success", false);
                result.put("message", "获取access_token失败");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "微信登录失败: " + e.getMessage());
        }
        
        return result;
    }
}
