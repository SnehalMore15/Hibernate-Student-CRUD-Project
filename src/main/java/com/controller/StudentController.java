package com.controller;

import java.util.Scanner;

import com.entity.Student;
import com.service.StudentService;

public class StudentController {

	public static void main(String[] args) {

		StudentService ss = new StudentService();

		try (Scanner sc = new Scanner(System.in)) {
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

			System.out.println("Enter student id to search");

			int searchId = sc.nextInt();

			Student student = ss.getStudent(searchId);

			System.out.println(student);

			System.out.println("Enter student id to update");
			int updateId = sc.nextInt();
			sc.nextLine();

			System.out.println("Enter new student name");
			String newName = sc.nextLine();

			System.out.println("Enter new course");
			String newCourse = sc.nextLine();

			System.out.println("Enter new fees");
			double newFees = sc.nextDouble();

			Student updatedStudent = new Student(updateId, newName, newCourse, newFees);

			String result = ss.updateData(updatedStudent, updateId);

			System.out.println(result);

			System.out.println("Enter student id to delete");
			int deleteId = sc.nextInt();

			String deleteResult = ss.deleteData(deleteId);

			System.out.println(deleteResult);

		}
	}
}