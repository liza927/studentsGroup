package org.example.studentsgroup;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "org.example")
public class StudentsGroupApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentsGroupApplication.class, args);

    }
}

