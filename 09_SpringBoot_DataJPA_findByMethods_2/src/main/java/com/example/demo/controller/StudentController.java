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
import org.springframework.web.bind.annotation.RequestParam;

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
	
	@GetMapping("/getMaleStudents")
	public ResponseEntity<List<Student>> getAllMaleStudents() {
		List<Student> maleStudents = service.getMaleStudents();
		return new ResponseEntity<List<Student>>(maleStudents, HttpStatus.OK);
	}
	
	@GetMapping("/getFemaleStudents")
	public ResponseEntity<List<Student>> getAllFemaleStudents() {
		List<Student> femaleStudents = service.getFemaleStudents();
		return new ResponseEntity<List<Student>>(femaleStudents , HttpStatus.OK);
	}
	
	@GetMapping("/getAboveRankStudent")
	public ResponseEntity<List<Student>> getStudentsWithAboveRank() {
          List<Student> stundentsWithRank = service.getStudentsWithRank();	
          return new ResponseEntity<List<Student>>(stundentsWithRank , HttpStatus.OK);
		
	}
	
	@GetMapping("/getBelowRankStudent") 
	public ResponseEntity<List<Student>> getStudentWithBelowRank() {
		List<Student> studentWithBelowRank = service.getStudentWithBelowRank();
		return new ResponseEntity<List<Student>>(studentWithBelowRank , HttpStatus.OK);
	}
	
	@GetMapping("/getMaleWithRank")
	public ResponseEntity<List<Student>> getMalesWithRank() {
		List<Student> maleStudentWithRank = service.getMaleStudentWithRank();
		return new ResponseEntity<List<Student>>(maleStudentWithRank , HttpStatus.OK);
	}
	
	
}
