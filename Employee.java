package com.example.demo;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Employee {
    private int empid;
    private String name;
    public int getEmpid() {
        return empid;
    }
    public void setEmpid(int empid) {
        this.empid = empid;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    @PostConstruct
   public void start() {
        System.out.println("Bean is initialized @PostConstruct");
    }

    @PreDestroy
    public void stop() {
        System.out.println("Bean is destroyed @PreDestroy");
    }
    
    @Override
    public String toString() {
        return "Employee [empid=" + empid + ", name=" + name + "]";
    }

    
}

