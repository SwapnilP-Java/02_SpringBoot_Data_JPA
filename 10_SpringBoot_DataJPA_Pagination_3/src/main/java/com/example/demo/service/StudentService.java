package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repo.StudentRepo;

@Service
public class StudentService {

    private StudentRepo repo;
	
    @Autowired
    public StudentService(StudentRepo repo) {
		this.repo = repo;
	}
	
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
	
	// PAGINATION LOGIC
	public Page<Student> getStudentsWithPagination(int pageNo , int pageSize) {
		PageRequest pageRequest = PageRequest.of(pageNo, pageSize);
		Page<Student> allStudents = repo.findAll(pageRequest);
		return allStudents;
	}
	
	// SORTING LOGIC
	public List<Student> getSortedStudents(String sortBy) {
		return repo.findAll(Sort.by(sortBy)); // Default it will be ascending no need to write like descending
//		return repo.findAll(Sort.by(sortBy).descending());
	}
	
	// Query By Example :- It is used to construct select query dynamically based on the given entity object data
	public List<Student> getStudentsByQBE() {
		Student student = new Student();
		student.setGender("M");
		student.setRank(101);
		Example<Student> example = Example.of(student);
		List<Student> students = repo.findAll(example);
		return students;
	}
	
}
