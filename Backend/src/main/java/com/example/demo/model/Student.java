package com.example.demo.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "students")
public class Student {

	@Id
	@NotBlank(message = "PRN number is required")
	@Column(name = "prn_number", nullable = false, unique = true)
	private String prnNumber;

	@NotBlank(message = "Student name is required")
	private String name;

	@NotBlank(message = "Course is required")
	private String course;

	@NotNull(message = "Year is required")
	private Integer year;

	@Pattern(regexp = "^[6-9][0-9]{9}$", message = "Invalid mobile number")
	@Column(name = "mobile_number", unique = true)
	private String mobileNumber;

	@Email(message = "Invalid email format")
	@Column(name = "email", unique = true)
	private String email;

	@NotBlank(message = "Parent name is required")
	private String parentName;

	@Pattern(regexp = "^[6-9][0-9]{9}$", message = "Invalid parent mobile number")
	private String parentMobile;

	private String address;

	@Column(nullable = false)
	private Boolean activeStatus = true;

	private LocalDate admissionDate;

	public Student() {
		this.admissionDate = LocalDate.now();
	}

	@Column(nullable = true)
	private Integer roomNumber;

	// Getters & Setters

	public String getPrnNumber() {
		return prnNumber;
	}

	public void setPrnNumber(String prnNumber) {
		this.prnNumber = prnNumber;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public Integer getYear() {
		return year;
	}

	public void setYear(Integer year) {
		this.year = year;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getParentName() {
		return parentName;
	}

	public void setParentName(String parentName) {
		this.parentName = parentName;
	}

	public String getParentMobile() {
		return parentMobile;
	}

	public void setParentMobile(String parentMobile) {
		this.parentMobile = parentMobile;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Boolean getActiveStatus() {
		return activeStatus;
	}

	public void setActiveStatus(Boolean activeStatus) {
		this.activeStatus = activeStatus;
	}

	public LocalDate getAdmissionDate() {
		return admissionDate;
	}

	public Integer getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(Integer roomNumber) {
		this.roomNumber = roomNumber;
	}

}
