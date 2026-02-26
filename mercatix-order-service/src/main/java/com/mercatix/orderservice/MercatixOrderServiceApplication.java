package com.mercatix.orderservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.mercatix.orderservice.client")
public class MercatixOrderServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MercatixOrderServiceApplication.class, args);
    }
}