package main;

import exception.StudentNotFoundException;
import model.Student;
import service.StudentService;
import util.InputValidator;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            int choice = InputValidator.getValidInt(scanner, "Enter your choice (1-6): ");

            try {
                switch (choice) {
                    case 1 -> {
                        int id = InputValidator.getValidInt(scanner, "Enter Student ID: ");
                        String name = InputValidator.getValidString(scanner, "Enter Name: ");
                        int age = InputValidator.getValidInt(scanner, "Enter Age: ");
                        String course = InputValidator.getValidString(scanner, "Enter Course: ");
                        service.addStudent(new Student(id, name, age, course));
                    }
                    case 2 -> {
                        List<Student> list = service.getAllStudents();
                        if (list.isEmpty()) {
                            System.out.println("No student records found.");
                        } else {
                            System.out.println("\n--- Student Records ---");
                            list.forEach(System.out::println);
                        }
                    }
                    case 3 -> {
                        int id = InputValidator.getValidInt(scanner, "Enter Student ID to search: ");
                        Student found = service.findStudentById(id);
                        System.out.println("Found: " + found);
                    }
                    case 4 -> {
                        int id = InputValidator.getValidInt(scanner, "Enter Student ID to update: ");
                        String name = InputValidator.getValidString(scanner, "Enter New Name: ");
                        int age = InputValidator.getValidInt(scanner, "Enter New Age: ");
                        String course = InputValidator.getValidString(scanner, "Enter New Course: ");
                        service.updateStudent(id, name, age, course);
                    }
                    case 5 -> {
                        int id = InputValidator.getValidInt(scanner, "Enter Student ID to delete: ");
                        service.deleteStudent(id);
                    }
                    case 6 -> {
                        System.out.println("Exiting Student Management System.");
                        scanner.close();
                        return;
                    }
                    default -> System.out.println("Invalid choice! Please select between 1 and 6.");
                }
            } catch (StudentNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}