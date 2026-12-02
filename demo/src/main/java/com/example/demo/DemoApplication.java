package com.example.demo;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);

		System.out.println("hello world");

        BeanFactory context = null;
        Employee emp = context.getBean(Employee.class);
		emp.code();

		Employee emp2 = context.getBean(Employee.class);
		emp2.code();

	}

}
