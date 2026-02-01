package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.StudentEntity;
import com.example.demo.repo.StudentRepo;

@Service
public class StudentService {

	@Autowired
    private StudentRepo repo;
	
	public String saveStudent(StudentEntity student) {
		repo.save(student);
		return "Student data has been saved";
	}
}
