package com.example.demo.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.demo.config.AppConfig;
import com.example.demo.model.Student;

public class MainApp {

    public static void main(String[] args) {

        // Load Spring container using config class
        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // Get Student object from Spring container
        Student s = context.getBean(Student.class);

        // Call method
        s.display();
    }
}