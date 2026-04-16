package com.pkb.controller;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.pkb.common.Result;
import com.pkb.entity.LoginRequest;
import com.pkb.entity.User;
import com.pkb.service.SmsService;
import com.pkb.service.UserService;
import com.pkb.service.WechatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private SmsService smsService;
    
    @Autowired
    private WechatService wechatService;
    
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    
    @Autowired
    private StringRedisTemplate redisTemplate;
    
    @Value("${jwt.secret}")
    private String jwtSecret;
    
    @Value("${jwt.expiration}")
    private Long jwtExpiration;
    
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody LoginRequest request) {
        User user = userService.findByUsername(request.getUsername());
        if (user == null) {
            return Result.error("用户不存在");
        }
        
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return Result.error("密码错误");
        }
        
        return Result.success(generateLoginResult(user));
    }
    
    @PostMapping("/sms/send")
    public Result<String> sendSmsCode(@RequestBody Map<String, String> params) {
        String phoneNumber = params.get("phone");
        if (phoneNumber == null || !phoneNumber.matches("^1[3-9]\\d{9}$")) {
            return Result.error("请输入正确的手机号");
        }
        
        String key = "sms:limit:" + phoneNumber;
        String count = redisTemplate.opsForValue().get(key);
        if (count != null && Integer.parseInt(count) >= 5) {
            return Result.error("发送次数过多，请稍后再试");
        }
        
        boolean success = smsService.sendVerificationCode(phoneNumber);
        if (success) {
            redisTemplate.opsForValue().increment(key, 1);
            redisTemplate.expire(key, 1, TimeUnit.HOURS);
            return Result.success("验证码已发送");
        }
        return Result.error("验证码发送失败");
    }
    
    @PostMapping("/sms/login")
    public Result<Map<String, Object>> smsLogin(@RequestBody Map<String, String> params) {
        String phoneNumber = params.get("phone");
        String code = params.get("code");
        
        if (phoneNumber == null || !phoneNumber.matches("^1[3-9]\\d{9}$")) {
            return Result.error("请输入正确的手机号");
        }
        
        if (code == null || !code.matches("^\\d{6}$")) {
            return Result.error("请输入6位数字验证码");
        }
        
        if (!smsService.verifyCode(phoneNumber, code)) {
            return Result.error("验证码错误或已过期");
        }
        
        User user = userService.findByUsername(phoneNumber);
        if (user == null) {
            user = new User();
            user.setUsername(phoneNumber);
            user.setNickname("用户" + phoneNumber.substring(7));
            user.setRole("user");
            userService.save(user);
            user = userService.findByUsername(phoneNumber);
        }
        
        return Result.success(generateLoginResult(user));
    }
    
    @GetMapping("/wechat/qrcode")
    public Result<Map<String, String>> getWechatQrCode() {
        String url = wechatService.getQrCodeUrl();
        String ticket = url.substring(url.indexOf("state=") + 6);
        ticket = ticket.substring(0, ticket.indexOf("#"));
        
        Map<String, String> data = new HashMap<>();
        data.put("qrcodeUrl", url);
        data.put("ticket", ticket);
        return Result.success(data);
    }
    
    @GetMapping("/wechat/check")
    public Result<Map<String, Object>> checkWechatScan(@RequestParam String ticket) {
        Map<String, Object> status = wechatService.checkScanStatus(ticket);
        
        if ("success".equals(status.get("status"))) {
            String openId = (String) status.get("openId");
            User user = userService.findByUsername("wx_" + openId);
            if (user == null) {
                user = new User();
                user.setUsername("wx_" + openId);
                user.setNickname("微信用户");
                user.setRole("user");
                userService.save(user);
                user = userService.findByUsername("wx_" + openId);
            }
            status.put("token", generateToken(user));
            status.put("user", user);
        }
        
        return Result.success(status);
    }
    
    @GetMapping("/wechat/callback")
    public String wechatCallback(@RequestParam String code, @RequestParam String state) {
        Map<String, Object> userInfo = wechatService.getUserInfo(code);
        
        if (Boolean.TRUE.equals(userInfo.get("success"))) {
            String openId = (String) userInfo.get("openId");
            redisTemplate.opsForValue().set(
                "wechat:ticket:" + state, 
                "scanned:" + openId, 
                5, 
                TimeUnit.MINUTES
            );
            return "<script>window.close();</script>";
        }
        
        return "<script>alert('微信登录失败');window.close();</script>";
    }
    
    @PostMapping("/register")
    public Result<String> register(@RequestBody User user) {
        User existUser = userService.findByUsername(user.getUsername());
        if (existUser != null) {
            return Result.error("用户名已存在");
        }
        user.setRole("user");
        boolean success = userService.save(user);
        return success ? Result.success("注册成功") : Result.error("注册失败");
    }
    
    private Map<String, Object> generateLoginResult(User user) {
        String token = generateToken(user);
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("user", user);
        return data;
    }
    
    private String generateToken(User user) {
        return JWT.create()
                .withSubject(user.getUsername())
                .withClaim("userId", user.getId())
                .withClaim("role", user.getRole())
                .withExpiresAt(new Date(System.currentTimeMillis() + jwtExpiration))
                .sign(Algorithm.HMAC256(jwtSecret));
    }
}
