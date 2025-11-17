package com.student1.entity;

import java.io.Serializable;

public class ListEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String lastName;

	private String firstName;

	private int grade;

	private int classroom;

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public int getGrade() {
		return grade;
	}

	public void setGrade(int grade) {
		this.grade = grade;
	}

	public int getClassroom() {
		return classroom;
	}

	public void setClassroom(int classroom) {
		this.classroom = classroom;
	}

	@Override
	public String toString() {
		return "ListEntity{" +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(grade != 0 ? "grade=" + grade + "," : "") +
			(classroom != 0 ? "classroom=" + classroom + "," : "") +
			"}";
	}

}