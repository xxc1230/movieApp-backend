package com.softeem.moviesystemapi;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.softeem.moviesystemapi.Mapper")
public class MovieSystemApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(MovieSystemApiApplication.class, args);
    }

}
