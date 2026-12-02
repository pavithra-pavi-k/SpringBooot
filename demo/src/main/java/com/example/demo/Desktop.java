package com.example.demo;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class Desktop implements Computer {


    public void complie(){
        System.out.println("complie the code using desktop");
    }
}
