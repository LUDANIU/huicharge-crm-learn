package com.huicharge;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * @author 鲁昊天
 * @date 2024/12/17
 */
@EnableTransactionManagement
@EnableConfigurationProperties
@SpringBootApplication(scanBasePackages = "com.huicharge")
@MapperScan("com.huicharge.huichargecrm.mapper")
public class CrmApplication {

    public static void main(String[] args) {
        SpringApplication.run(CrmApplication.class, args);
    }
}