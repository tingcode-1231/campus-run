package com.example.campusrun;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.campusrun.mapper")
public class CampusRunApplication {
    public static void main(String[] args) {
        SpringApplication.run(CampusRunApplication.class, args);
    }
}