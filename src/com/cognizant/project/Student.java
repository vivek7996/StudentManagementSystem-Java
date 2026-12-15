package com.cognizant.project;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String studentId;
    private String name;
    private String email;
    private List<String> enrolledCourses;

    public Student(String studentId, String name, String email) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.enrolledCourses = new ArrayList<>();
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public List<String> getEnrolledCourses() { return enrolledCourses; }

    public void enrollCourse(String courseName) {
        if (!enrolledCourses.contains(courseName)) {
            enrolledCourses.add(courseName);
        }
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Email: %s | Courses: %s",
                studentId, name, email, enrolledCourses);
    }
}
