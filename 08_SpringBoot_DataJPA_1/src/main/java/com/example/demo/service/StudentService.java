package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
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
	
	public List<Student> saveStudents(List<Student> students) {
		 System.out.println("saveAll method");
         return repo.saveAll(students); // Prefer this only instead of findAllById()
// 		 return repo.findAllById(null);
	}
	
	// Pending Methods 
//       2. findAllById() 3.count() 4. existById(Id id) 5. deleteById(Id id) 
//       6. deleteById(Id id) 7. deleteALl()
	
	
}
