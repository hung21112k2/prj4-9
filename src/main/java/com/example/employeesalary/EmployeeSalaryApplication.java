package com.example.employeesalary;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication  // scan toàn bộ com.example.employeesalary.*
public class EmployeeSalaryApplication {
    public static void main(String[] args) {
        SpringApplication.run(EmployeeSalaryApplication.class, args);
    }
}

