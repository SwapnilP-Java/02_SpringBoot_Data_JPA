package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@RestController
public class StudentController {

	@Autowired
	private StudentService service;
	
	@GetMapping("/getStudentsSQL")
	public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> allStudents = service.getAllStudents();  
        return new ResponseEntity<>(allStudents , HttpStatus.OK);
	}
	
	@GetMapping("/getStudentHQL")
	public ResponseEntity<List<Student>> getStudents() {
		List<Student> students = service.getStudents();
		return new ResponseEntity<>(students , HttpStatus.OK);
		
	}
	
	@GetMapping("/getMaleStudent")
	public ResponseEntity<List<Student>> getMaleStudents() {
		List<Student> maleStudent = service.getMaleStudent();
		return new ResponseEntity<>(maleStudent , HttpStatus.OK);
	}
	
	@GetMapping("/getFemaleStudent")
	public ResponseEntity<List<Student>> getFemaleStudent() {
		List<Student> femaleStudent = service.getFemaleStudent();
		return new ResponseEntity<>(femaleStudent , HttpStatus.OK);
	}
	
	@GetMapping("/Above1000Rank")
	public ResponseEntity<List<Student>> getHighRankStudent() {
		List<Student> aboveRankedStudent = service.getAboveRankedStudent();
		return new ResponseEntity<>(aboveRankedStudent , HttpStatus.OK);
	}
	
	@GetMapping("/BelowRank/{rank}")
	public ResponseEntity<List<Student>> getLowRankStudent(@PathVariable Integer rank) {
		List<Student> belowRankedStudent = service.getBelowRankedStudent(rank);
		return new ResponseEntity<>(belowRankedStudent , HttpStatus.OK);
	}
	
	@GetMapping("/StudentWithRankAndGender")
	public ResponseEntity<List<Object[]>> getStudentWithRankAndGender() {
		List<Object[]> studentWithRankAndGender = service.getStudentWithRankAndGender();
		return new ResponseEntity<>(studentWithRankAndGender , HttpStatus.OK);
	}
	
	
//	@PostMapping("/save")
//	public ResponseEntity<String> saveStudent(@RequestBody Student student) {
//		
//		String saveStudent = service.saveStudent(student);
//		return new ResponseEntity<>(saveStudent , HttpStatus.OK);
//		
//	}
//	
//	@GetMapping("/findById/{id}")
//	public ResponseEntity<?> findStudent(@PathVariable Integer id) {
//		Optional<Student> byId = service.getById(id);
//		return new ResponseEntity<>(byId, HttpStatus.OK);
//	}
//	
//	@GetMapping("/getAll")
//	public ResponseEntity<List<Student>> getAllStudents() {
//		List<Student> all = service.getAll();
//		return new ResponseEntity<>(all , HttpStatus.OK);
//	}
//	
//	@GetMapping("/getMaleStudents")
//	public ResponseEntity<List<Student>> getAllMaleStudents() {
//		List<Student> maleStudents = service.getMaleStudents();
//		return new ResponseEntity<List<Student>>(maleStudents, HttpStatus.OK);
//	}
//	
//	@GetMapping("/getFemaleStudents")
//	public ResponseEntity<List<Student>> getAllFemaleStudents() {
//		List<Student> femaleStudents = service.getFemaleStudents();
//		return new ResponseEntity<List<Student>>(femaleStudents , HttpStatus.OK);
//	}
//	
//	@GetMapping("/getAboveRankStudent")
//	public ResponseEntity<List<Student>> getStudentsWithAboveRank() {
//          List<Student> stundentsWithRank = service.getStudentsWithRank();	
//          return new ResponseEntity<List<Student>>(stundentsWithRank , HttpStatus.OK);
//		
//	}
//	
//	@GetMapping("/getBelowRankStudent") 
//	public ResponseEntity<List<Student>> getStudentWithBelowRank() {
//		List<Student> studentWithBelowRank = service.getStudentWithBelowRank();
//		return new ResponseEntity<List<Student>>(studentWithBelowRank , HttpStatus.OK);
//	}
//	
//	@GetMapping("/getMaleWithRank")
//	public ResponseEntity<List<Student>> getMalesWithRank() {
//		List<Student> maleStudentWithRank = service.getMaleStudentWithRank();
//		return new ResponseEntity<List<Student>>(maleStudentWithRank , HttpStatus.OK);
//	}
	
	  // Custom Query Demonstration
	@DeleteMapping("/delete/{Id}")
	public ResponseEntity<?> deleteStudent(@PathVariable Integer Id){
		String deleteStudent = service.deleteStudent(Id);
		return ResponseEntity.ok(deleteStudent);
	}
	
	// PUT :- localhost:8080/update?Id=114&rank=100 (URL for below method)
	@PutMapping("/update")
	public ResponseEntity<?> updateStudent(@RequestParam Integer Id , @RequestParam Integer rank) {
		String updateStudent = service.updateStudent(Id, rank);
		return ResponseEntity.ok(updateStudent);
	}
	
	@PostMapping("/insert")
	public ResponseEntity<?> insertStudent(@RequestBody Student student) {
		String insertStudent = service.insertStudent(student.getId() , student.getName() , student.getRank() , student.getGender());
		return ResponseEntity.ok(insertStudent);
	}
	
}
