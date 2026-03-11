package com.example.demo; // Notice we added .demo here to match your folders!

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentManagementApplication {

    public static void main(String[] args) {
        // This line starts the entire application
        SpringApplication.run(StudentManagementApplication.class, args);
    }

}