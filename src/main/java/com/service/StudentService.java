package com.service;

import com.dao.StudentDao;

import com.entity.Student;

public class StudentService {

	public String insertData(Student s) {

		StudentDao dao = new StudentDao();

		return dao.insertData(s);
	}

	public Student getStudent(int id) {

		StudentDao dao = new StudentDao();

		return dao.getStudent(id);
	}

	public String updateData(Student s, int id) {

		StudentDao dao = new StudentDao();

		return dao.updateData(s, id);
	}

	public String deleteData(int id) {

		StudentDao dao = new StudentDao();

		return dao.deleteData(id);
	}

}