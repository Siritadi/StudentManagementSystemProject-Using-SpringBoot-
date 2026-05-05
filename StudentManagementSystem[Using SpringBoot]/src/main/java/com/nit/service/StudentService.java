package com.nit.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nit.entity.Student;

public interface StudentService {
	public List<Student> getAllStudent();
	public Student getStudentBYId(int id);
	public void saveStudent(Student s);
	public Student updateStudent(int id,Student s);
	public String deleteStudent(int id);
}
