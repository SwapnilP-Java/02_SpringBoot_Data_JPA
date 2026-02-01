package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.entity.Student;

import jakarta.transaction.Transactional;

@Repository
public interface StudentRepo extends CrudRepository<Student , Integer>{

	// FindBy___Methods
	public List<Student> findByGender(String gender);
	public List<Student> findByRankGreaterThan(Integer rank);
	public List<Student> findByRankLessThanEqual(Integer rank);
	public List<Student> findByGenderAndRankGreaterThanEqual(String gender , Integer rank);
	
	// CustomQuery (SBMS Lec = 23)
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
	
	// Custom Query Demonstration (Lec = 25)
	// 1 Delete Method
	@Query("delete from Student where id=:id")
	@Modifying
	@Transactional
	public void deleteStudent(Integer id);
	
	// 2 Update Method
	@Query("update Student set rank=:rank where id = :Id")
	@Modifying
	@Transactional
	public void updateStudent(Integer Id , Integer rank);
	
	// 3 Insert Method :- Inserting a record with custom HQL query is not possible
//	@Query("insert into Student values(:id, :name, :rank, :gender)")
//	@Modifying
//	@Transactional
//	public void insertStudent(Integer id , String name , Integer rank , String gender);
	
	// For Insert record We need to use the native SQL Query instead of Custom HQL Query
	@Query(value = "insert into student_dtls(student_id,student_name,student_rank,student_gender)values(:id, :name, :rank, :gender)" , nativeQuery = true)
	@Modifying
	@Transactional
	public void insertStudent(Integer id , String name , Integer rank , String gender);
          
}
