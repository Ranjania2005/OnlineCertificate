package com.example.OnlineCertificate.main;

import com.example.OnlineCertificate.model.*;
import com.example.OnlineCertificate.service.*;

import java.util.Scanner;


public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CourseService courseService = new CourseService();
        StudentService studentService = new StudentService();
        InstructorService instructorService = new InstructorService();

        while (true) {
            System.out.println("\n---- MAIN MENU ----");
            System.out.println("1. Add Course");
            System.out.println("2. View Courses");
            System.out.println("3. Add Student");
            System.out.println("4. View Students");
            System.out.println("5. Add Instructor");
            System.out.println("6. View Instructors");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Course ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Course Name: ");
                    String cname = sc.nextLine();
                    System.out.print("Duration (months): ");
                    int dur = sc.nextInt();
                    courseService.addCourse(new Course(cid, cname, dur));
                    break;

                case 2:
                    courseService.viewCourses();
                    break;

                case 3:
                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Student Name: ");
                    String sname = sc.nextLine();
                    studentService.addStudent(new Student(sid, sname));
                    break;

                case 4:
                    studentService.viewStudents();
                    break;

                case 5:
                    System.out.print("Instructor ID: ");
                    int iid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Instructor Name: ");
                    String iname = sc.nextLine();
                    System.out.print("Department: ");
                    String dept = sc.nextLine();
                    instructorService.addInstructor(new Instructor(iid, iname, dept));
                    break;

                case 6:
                    instructorService.viewInstructors();
                    break;

                case 7:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
