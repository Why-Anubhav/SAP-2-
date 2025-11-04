package com.example.di;

public class Student {
    private final Course course;

    public Student(Course course) {
        this.course = course;
    }

    public void study() {
        System.out.println("Student is studying: " + course.getName());
    }

    public Course getCourse() {
        return course;
    }

    @Override
    public String toString() {
        return "Student{course=" + course + "}";
    }
}
