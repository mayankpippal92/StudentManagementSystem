package com.studentmanagementsystem.main;

import com.studentmanagementsystem.dao.StudentDao;
import com.studentmanagementsystem.dao.StudentDaoInterface;
import com.studentmanagementsystem.model.Student;

import java.util.Scanner;

public class Client {

    public static void main(String[] args) {

        StudentDaoInterface dao = new StudentDao();
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Student Management Application");

        while (true) {

            System.out.println("\n1. Add Student");
            System.out.println("2. Show All Students");
            System.out.println("3. Exit");
            System.out.println("4. Delete");
            System.out.println("5. Update");
            System.out.print("Enter your choice: ");

            int ch = sc.nextInt();
            sc.nextLine(); // 🔥 IMPORTANT (consume leftover newline)

            switch (ch) {

                case 1:
                    System.out.println("\n--- Add Student ---");

                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter student's college name: ");
                    String clgName = sc.nextLine();

                    System.out.print("Enter student's city: ");
                    String city = sc.nextLine();

                    System.out.print("Enter percentage: ");
                    double percentage = sc.nextDouble();
                    sc.nextLine(); // consume newline

                    Student stu = new Student(name, clgName, city, percentage);

                    boolean ans = dao.insertStudent(stu);

                    if (ans) {
                        System.out.println("Record inserted successfully.");
                    } else {
                        System.out.println("Something went wrong.");
                    }
                    break;

                case 2:
                    System.out.println("\n--- Show All Students ---");
                    dao.showAllStudent();
                    break;

                case 3:
                    System.out.println("Thank you for visiting.");
                    System.exit(0);
                    break;

                case 4:
                    System.out.print("Enter roll number to delete: ");
                    int delRoll = sc.nextInt();
                    sc.nextLine();

                    boolean deleted = dao.delete(delRoll);

                    if (deleted) {
                        System.out.println("Student deleted successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;
                case 5:
                    System.out.print("Enter roll number to update: ");
                    int upRoll = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter new college name: ");
                    String newClg = sc.nextLine();

                    System.out.print("Enter new city: ");
                    String newCity = sc.nextLine();

                    System.out.print("Enter new percentage: ");
                    double newPer = sc.nextDouble();
                    sc.nextLine();

                    Student updatedStudent = new Student(newName, newClg, newCity, newPer);

                    boolean updated = dao.update(upRoll, null, 0, updatedStudent);

                    if (updated) {
                        System.out.println("Student updated successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                default:
                    System.out.println("Please enter a valid number.");
            }
        }
    }
}
