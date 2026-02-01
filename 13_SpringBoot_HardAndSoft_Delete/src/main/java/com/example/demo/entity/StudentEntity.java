package com.example.demo.entity;

import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "STUDENT_ENTITY")
public class StudentEntity {

	@Id
	@Column(name = "Student_ID")
	private Integer id;

	@Column(name = "Student_Name")
	private String name;

	@Column(name = "Student_Rank")
	private Integer rank;

	@Column(name = "Student_Gender")
	private String gender;

	@Column(name = "Active-Switch")
	private String active_Sw;
	
	@CreationTimestamp
	@Column(name = "CREATED_DATE" , updatable = false)
	private LocalDateTime createDate;
	
	@UpdateTimestamp
	@Column(name = "UPDATED_DATE" , insertable = false)
	private LocalDateTime updateDate;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getRank() {
		return rank;
	}

	public void setRank(Integer rank) {
		this.rank = rank;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getActive_Sw() {
		return active_Sw;
	}

	public void setActive_Sw(String active_Sw) {
		this.active_Sw = active_Sw;
	}

	public LocalDateTime getCreateDate() {
		return createDate;
	}

	public void setCreateDate(LocalDateTime createDate) {
		this.createDate = createDate;
	}

	public LocalDateTime getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(LocalDateTime updateDate) {
		this.updateDate = updateDate;
	}

}
