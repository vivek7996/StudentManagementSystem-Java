package com.cognizant.project;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentService service = new StudentService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Enroll in Course");
            System.out.println("3. Search Student by ID");
            System.out.println("4. View All Students");
            System.out.println("5. Filter Students by Course");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        String id = scanner.nextLine();
                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine();
                        service.addStudent(new Student(id, name, email));
                        break;

                    case 2:
                        System.out.print("Enter Student ID: ");
                        String sId = scanner.nextLine();
                        System.out.print("Enter Course Name: ");
                        String course = scanner.nextLine();
                        service.enrollStudentInCourse(sId, course);
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        String searchId = scanner.nextLine();
                        System.out.println(service.getStudentById(searchId));
                        break;

                    case 4:
                        service.displayAllStudents();
                        break;

                    case 5:
                        System.out.print("Enter Course Name: ");
                        String filterCourse = scanner.nextLine();
                        List<Student> matched = service.findStudentsByCourse(filterCourse);
                        matched.forEach(System.out::println);
                        break;

                    case 6:
                        System.out.println("Exiting...");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid option.");
                }
            } catch (StudentNotFoundException e) {
                System.out.println("Alert: " + e.getMessage());
            }
        }
    }
}
