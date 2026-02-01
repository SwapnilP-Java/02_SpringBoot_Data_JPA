package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@RestController
public class StudentController {

	@Autowired
	private StudentService service;
	
	@PostMapping("/save")
	public ResponseEntity<String> saveStudent(@RequestBody Student student) {
		
		String saveStudent = service.saveStudent(student);
		
		return new ResponseEntity<>(saveStudent , HttpStatus.OK);
		
	}
	
	@GetMapping("/findById/{id}")
	public ResponseEntity<?> findStudent(@PathVariable Integer id) {
		Optional<Student> byId = service.getById(id);
		return new ResponseEntity<>(byId, HttpStatus.OK);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Student>> getAllStudents() {
		List<Student> all = service.getAll();
		return new ResponseEntity<>(all , HttpStatus.OK);
	}
	
	@PostMapping("/saveAll")
	public ResponseEntity<List<Student>> saveStudentsInDb(@RequestBody List<Student> students) {
		List<Student> saveStudents = service.saveStudents(students);
		return new ResponseEntity<List<Student>>(saveStudents, HttpStatus.OK);
	}
	
}
