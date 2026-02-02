package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DependencyConstructorApplication {

    public static void main(String[] args) {

        ApplicationContext ac =
                SpringApplication.run(DependencyConstructorApplication.class, args);

        student st = ac.getBean(student.class);
        st.study();   
        st.uselap();
    }
}
