package com.mercatix.userservice;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "Mercatix User Service API",
                version = "1.0",
                description = "API para gestión de usuarios de la plataforma Mercatix"
        )
)
public class MercatixUserServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MercatixUserServiceApplication.class, args);
    }
}