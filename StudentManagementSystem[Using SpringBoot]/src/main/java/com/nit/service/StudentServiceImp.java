package com.nit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.Student;
import com.nit.repository.StudentRepo;

@Service
public class StudentServiceImp implements StudentService{
	@Autowired
	StudentRepo repo;

	@Override
	public List<Student> getAllStudent() {
		// TODO Auto-generated method stub
		List<Student> student=repo.findAll();
		return student;
	}

	@Override
	public Student getStudentBYId(int id) {
		// TODO Auto-generated method stub
		Student s=repo.findById(id).get();
		return s;
	}

	@Override
	public void saveStudent(Student s) {
		// TODO Auto-generated method stub
		repo.save(s);
		
	}

	@Override
	public Student updateStudent(int id, Student s) {

	    Student s1 = repo.findById(id).get();

	    s1.setFirstname(s.getFirstname());
	    s1.setLastname(s.getLastname());
	    s1.setEmail(s.getEmail());

	    return repo.save(s1);
	}
	@Override
	public String deleteStudent(int id) {
		// TODO Auto-generated method stub
		Student s=repo.findById(id).get();
		repo.delete(s);
		return "deleted";
	}
}
