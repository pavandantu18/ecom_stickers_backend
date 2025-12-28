package com.pavan.ecom_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
//@ComponentScan(basePackages = {"com.pavan.ecom_backend.controllers"})
public class EcomBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcomBackendApplication.class, args);
    }

}
