package com.example.di;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        // Initialize Spring context using Java-based configuration
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);

        // Retrieve the Student bean; Course is injected by Spring
        Student student = ctx.getBean(Student.class);

        System.out.println("Retrieved Student bean: " + student);
        student.study();
        System.out.println("Student's Course via getter: " + student.getCourse());

        ctx.close();
    }
}
