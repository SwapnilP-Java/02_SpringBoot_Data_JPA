package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.example.demo.entity.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student , Integer>{
	
    //	FindBy___ Methods
	public List<Student> findByGender(String gender);
	public List<Student> findByRankGreaterThan(Integer rank);
	public List<Student> findByRankLessThanEqual(Integer rank);
	public List<Student> findByGenderAndRankGreaterThanEqual(String gender , Integer rank);
	
	// CustomQuery 	 
   // (This is Native SQL Query)
	@Query(value = "select * from STUDENT_DTLS" , nativeQuery = true )
	public List<Student> getAllStudents();
	
    // (This is HQL Query)
	@Query("from Student")
	public List<Student> getStudents();
	
	@Query("from Student s where s.gender = :gender")
	public List<Student> getMaleStudent(String gender);
	
	@Query("from Student s where s.gender = :gender")
	public List<Student> getFemaleStudent(String gender);
	
	@Query("from Student s where s.rank >= :rank")
	public List<Student> getAboveRankStudent(Integer rank);
	
	@Query("from Student s where s.rank <= :rank")
	public List<Student> getBelowRankStudent(Integer rank);
	
	@Query("select s.rank,s.gender from Student s")
	public List<Object[]> getStudentWithRankAndGender();
	
//	@Query("select s.rank,s.gender from Student s where s.rank<=100")
//  Above Query is combination of Selection and Projection	
}
