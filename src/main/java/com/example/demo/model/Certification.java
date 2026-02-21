package com.example.demo.model;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 1;
    private String name = "Spring Course";
    private String date = "2026";

    public String toString(){
        return id+" "+name+" "+date;
    }
}