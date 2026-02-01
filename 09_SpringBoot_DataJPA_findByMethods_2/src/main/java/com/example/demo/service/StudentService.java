package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repo.StudentRepo;

@Service
public class StudentService {

    private StudentRepo repo;
	
    public StudentService(StudentRepo repo) {
		this.repo = repo;
	}

	public String saveStudent(Student student) {
		repo.save(student);
		return "Student record has been saved";
	}
	
	public Optional<Student> getById(Integer id) {
		Optional<Student> studentById = repo.findById(id);
		return studentById;
	}
	
	public List<Student> getAll() {
		return repo.findAll();
	}
	
	public List<Student> getMaleStudents() {
		return repo.findByGender("M");
	}
	
	public List<Student> getFemaleStudents() {
		return repo.findByGender("F");
	}
	
	public List<Student> getStudentsWithRank() {
		return repo.findByRankGreaterThan(1000);
	}
	
	public List<Student> getStudentWithBelowRank() {
		return repo.findByRankLessThanEqual(101);
	}
	
	public List<Student> getMaleStudentWithRank() {
		return repo.findByGenderAndRankGreaterThanEqual("M" , 1000);
	}
	
}
