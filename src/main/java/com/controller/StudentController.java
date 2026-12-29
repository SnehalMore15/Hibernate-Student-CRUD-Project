package com.controller;

import java.util.Scanner;

import com.entity.Student;
import com.service.StudentService;

public class StudentController {

    public static void main(String[] args) {

        StudentService ss = new StudentService();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter student id");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter student name");
        String name = sc.nextLine();

        System.out.println("Enter course");
        String course = sc.nextLine();

        System.out.println("Enter fees");
        double fees = sc.nextDouble();

        Student s = new Student(id, name, course, fees);

        ss.insertData(s);
    }
}