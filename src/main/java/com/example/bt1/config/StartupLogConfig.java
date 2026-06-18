package com.example.bt1.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StartupLogConfig {
    private static final Logger log = LoggerFactory.getLogger(StartupLogConfig.class);

    @Bean
    CommandLineRunner bt1Runner() {
        return args -> {
            log.info("BT1 đã khởi động.");
            log.info("Hãy gọi GET http://localhost:8080/api/v1/employees để kiểm tra Spring Security mặc định.");
            log.info("Nếu chưa xác thực, hệ thống sẽ trả về 401 Unauthorized.");
            log.info("Đăng nhập mặc định bằng username 'user' và mật khẩu sinh tự động trong log: Using generated security password.");
        };
    }
}
