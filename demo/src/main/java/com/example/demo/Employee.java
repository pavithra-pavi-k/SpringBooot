package com.example.demo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Employee {

    Employee(){
        System.out.println("employee constructor");
    }


    @Autowired
    @Qualifier("laptop")
    private Computer com;

    @Value("10")
     private int age;

//    @Autowired
//    Employee(Laptop lap){
//
//    }

    public int getAge() {
        return age;
    }

//    @Value("23")
//    public void setAge(int age) {
//        System.out.println("heloo");
//        this.age = age;
//    }

    //    @Autowired
//    public void setLap(Laptop lap) {
//        this.lap = lap;
//    }
    void code(){
        lap.complie();
        System.out.println("coding");
    }
}
