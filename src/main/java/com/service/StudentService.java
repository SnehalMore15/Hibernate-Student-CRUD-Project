package com.service;

import com.dao.StudentDao;
import com.entity.Student;

public class StudentService {

    public String insertData(Student s) {

        StudentDao dao = new StudentDao();

        return dao.insertData(s);
    }
}h