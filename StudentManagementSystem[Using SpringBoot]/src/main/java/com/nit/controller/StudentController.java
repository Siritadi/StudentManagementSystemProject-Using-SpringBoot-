package com.nit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


import com.nit.entity.Student;
import com.nit.service.StudentService;

import org.springframework.ui.Model;

@Controller
public class StudentController 
{
	@Autowired
	StudentService service;
	@GetMapping("/")
	public String showNewForm(Model model)
	{
		model.addAttribute("students",service.getAllStudent());
		return "index";
	}
	@GetMapping("/showNewStudentForm")
	public String showNewStudentForm(Model model)
	{
		Student student=new Student();
		model.addAttribute("student",student);
		return "new_student";
	}
	@PostMapping("/saveStudent")
	public String saveStudent(@ModelAttribute("student") Student s)
	{
		service.saveStudent(s);
		return "redirect:/";
	}
	@GetMapping("/showFormForUpdate/{id}")
	public String showFormOfUpdate(@PathVariable int id,Model model)
	{
		Student s=service.getStudentBYId(id);
		model.addAttribute("student",s);
		return "update_student";
	}
	@PostMapping("/updateStudent")
	public String updateStudent(@ModelAttribute Student student) {
	    service.updateStudent(student.getId(), student);
	    return "redirect:/";
	}
		
	
	@GetMapping("/deleteStudent/{id}")
	public String deleteStudent(@PathVariable int id)
	{
		service.deleteStudent(id);
		return "redirect:/";
	}
	
}
