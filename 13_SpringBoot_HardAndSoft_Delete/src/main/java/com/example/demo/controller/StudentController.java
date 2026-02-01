package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.StudentEntity;
import com.example.demo.service.StudentService;

@RestController
public class StudentController {

	@Autowired
	private StudentService service;
	
	@PostMapping("/save") 
	public ResponseEntity<?> saveUser(@RequestBody StudentEntity student) {
		String saveStudent = service.saveStudent(student);
		return ResponseEntity.ok(saveStudent);
	}
	
	@GetMapping("/soft_delete/{Id}")
	public ResponseEntity<?> softDelete(@PathVariable Integer Id) {
		String softDelete = service.softDelete(Id);
		return ResponseEntity.ok(softDelete);
	}
	
}
