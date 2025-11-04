package com.example.di;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Course course() {
        // define the Course bean
        return new Course("Computer Science");
    }

    @Bean
    public Student student() {
        // inject Course into Student via constructor
        return new Student(course());
    }
}
