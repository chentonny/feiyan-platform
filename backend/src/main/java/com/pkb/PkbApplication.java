package com.pkb;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.pkb.mapper")
public class PkbApplication {
    public static void main(String[] args) {
        SpringApplication.run(PkbApplication.class, args);
    }
}
