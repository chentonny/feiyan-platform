package com.pkb.service.impl;

import com.github.qcloudsms.SmsSingleSender;
import com.github.qcloudsms.SmsSingleSenderResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@Service
public class SmsServiceImpl implements com.pkb.service.SmsService {
    
    @Value("${sms.appid:1400746116}")
    private int appId;
    
    @Value("${sms.appkey:9acfc55a19ee6c9038f7c6fbda3d14c2}")
    private String appKey;
    
    @Value("${sms.template-id:1564905}")
    private int templateId;
    
    @Value("${sms.sign-name:飞燕知识平台}")
    private String signName;
    
    private final StringRedisTemplate redisTemplate;
    
    private static final String CODE_PREFIX = "sms:code:";
    private static final long CODE_EXPIRE_MINUTES = 5;
    
    public SmsServiceImpl(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }
    
    @Override
    public boolean sendVerificationCode(String phoneNumber) {
        String code = generateCode();
        
        try {
            SmsSingleSender sender = new SmsSingleSender(appId, appKey);
            String[] params = {code, String.valueOf(CODE_EXPIRE_MINUTES)};
            SmsSingleSenderResult result = sender.sendWithParam("86", phoneNumber, templateId, params, signName, "", "");
            
            if (result.result == 0) {
                redisTemplate.opsForValue().set(
                    CODE_PREFIX + phoneNumber, 
                    code, 
                    CODE_EXPIRE_MINUTES, 
                    TimeUnit.MINUTES
                );
                return true;
            }
            System.err.println("短信发送失败: " + result.errMsg);
            return false;
        } catch (Exception e) {
            System.err.println("短信发送异常: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean verifyCode(String phoneNumber, String code) {
        String key = CODE_PREFIX + phoneNumber;
        String savedCode = redisTemplate.opsForValue().get(key);
        
        if (savedCode != null && savedCode.equals(code)) {
            redisTemplate.delete(key);
            return true;
        }
        return false;
    }
    
    private String generateCode() {
        Random random = new Random();
        int code = 100000 + random.nextInt(900000);
        return String.valueOf(code);
    }
}
