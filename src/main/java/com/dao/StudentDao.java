package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Student;

public class StudentDao {

	public String insertData(Student s) {

		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Student.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();

		Transaction tr = ss.beginTransaction();

		ss.persist(s);

		tr.commit();
		ss.close();
		sf.close();

		return "Inserted Successfully!";
	}

	public String deleteData(int id) {

		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Student.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();

		Transaction tr = ss.beginTransaction();

		Student s = ss.get(Student.class, id);
		if (s != null) {
			ss.remove(s);
		}

		tr.commit();
		ss.close();
		sf.close();

		return "Deleted Successfully!";
	}

	public String updateData(Student s, int id) {

		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Student.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();

		Transaction tr = ss.beginTransaction();

		Student student = ss.get(Student.class, id);

		if (student != null) {
			student.setStudentName(s.getStudentName());
			student.setCourse(s.getCourse());
			student.setFees(s.getFees());
		}

		tr.commit();
		ss.close();
		sf.close();

		return "Updated Successfully!";
	}

	public Student getStudent(int id) {

		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Student.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();

		Student s = ss.get(Student.class, id);

		ss.close();
		sf.close();

		return s;
	}
}