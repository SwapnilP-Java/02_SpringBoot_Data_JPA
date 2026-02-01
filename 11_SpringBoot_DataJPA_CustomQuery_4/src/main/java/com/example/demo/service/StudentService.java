package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repo.StudentRepo;

@Service
public class StudentService {

	@Autowired
    private StudentRepo repo;
	
    public List<Student> getAllStudents() {
    	return repo.getAllStudents();
    }
    
    public List<Student> getStudents() {
    	return repo.getStudents();
    }
    
    public List<Student> getMaleStudent() {
    	 return repo.getMaleStudent("M");
    }
    
    public List<Student> getFemaleStudent() {
    	return repo.getFemaleStudent("F");
    }
    
    public List<Student> getAboveRankedStudent() {
    	return repo.getAboveRankStudent(1000);
    }
    
    public List<Student> getBelowRankedStudent(Integer rank) {
    	return repo.getBelowRankStudent(rank);
    }
    
    public List<Object[]> getStudentWithRankAndGender() {
    	return repo.getStudentWithRankAndGender();
    }
     
//	public String saveStudent(Student student) {
//		repo.save(student);
//		return "Student record has been saved";
//	}
//	
//	public Optional<Student> getById(Integer id) {
//		Optional<Student> studentById = repo.findById(id);
//		return studentById;
//	}
//	
//	public List<Student> getAll() {
//		return repo.findAll();
//	}
//	
//	public List<Student> getMaleStudents() {
//		return repo.findByGender("M");
//	}
//	
//	public List<Student> getFemaleStudents() {
//		return repo.findByGender("F");
//	}
//	
//	public List<Student> getStudentsWithRank() {
//		return repo.findByRankGreaterThan(1000);
//	}
//	
//	public List<Student> getStudentWithBelowRank() {
//		return repo.findByRankLessThanEqual(101);
//	}
//	
//	public List<Student> getMaleStudentWithRank() {
//		return repo.findByGenderAndRankGreaterThanEqual("M" , 1000);
//	}
    
    // Custom Query Demonstration
    // 1st Method :- Delete Method
    public String deleteStudent(Integer id) {
    	Optional<Student> byId = repo.findById(id);
    	if(byId.isPresent()) {
    		repo.deleteStudent(id);
    		return "Deleted Succesfully";
    	}
    		return "Student not found with ID";
    }
    
    // 2nd Method :- Update Method
    public String updateStudent(Integer Id , Integer rank) {
    	Optional<Student> byId = repo.findById(Id);
    	if(byId.isPresent()) {
    		repo.updateStudent(Id, rank);
    		return "Student has been Updated";
    	}
    	return "Student not found with ID";
    }
    
    // 3rd Method :- Insert Method
    public String insertStudent(Integer Id , String name , Integer rank , String gender) {
    	repo.insertStudent(Id, name, rank, gender);    
    	return "Student Record Inserted";
    	
    }
	
}
