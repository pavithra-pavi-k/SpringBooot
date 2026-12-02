package org.example.springbooth2database;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringbootH2DatabaseApplication {

    public static void main(String[] args) {
         ApplicationContext context = SpringApplication.run(SpringbootH2DatabaseApplication.class, args);
        System.out.println("hello");
    }

}
