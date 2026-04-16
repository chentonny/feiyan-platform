package com.pkb.config;

import com.pkb.entity.User;
import com.pkb.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        User admin = userMapper.findByUsername("admin");
        if (admin != null) {
            admin.setPassword(passwordEncoder.encode("admin123"));
            userMapper.updatePassword(admin.getId(), admin.getPassword());
            System.out.println("===========================================");
            System.out.println("管理员密码已重置为: admin123");
            System.out.println("===========================================");
        }
    }
}
