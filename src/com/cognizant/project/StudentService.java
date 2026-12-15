package com.cognizant.project;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StudentService {
    private Map<String, Student> studentDatabase = new HashMap<>();

    public void addStudent(Student student) {
        if (studentDatabase.containsKey(student.getStudentId())) {
            System.out.println("Error: Student ID already exists.");
            return;
        }
        studentDatabase.put(student.getStudentId(), student);
        System.out.println("Student added successfully.");
    }

    public Student getStudentById(String id) throws StudentNotFoundException {
        Student student = studentDatabase.get(id);
        if (student == null) {
            throw new StudentNotFoundException("No student found with ID: " + id);
        }
        return student;
    }

    public void enrollStudentInCourse(String id, String course) throws StudentNotFoundException {
        Student student = getStudentById(id);
        student.enrollCourse(course);
        System.out.println(student.getName() + " enrolled in " + course);
    }

    public void displayAllStudents() {
        if (studentDatabase.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        studentDatabase.values().forEach(System.out::println);
    }

    public List<Student> findStudentsByCourse(String courseName) {
        return studentDatabase.values().stream()
                .filter(s -> s.getEnrolledCourses().contains(courseName))
                .collect(Collectors.toList());
    }
}
