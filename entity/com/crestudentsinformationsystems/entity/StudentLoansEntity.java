package com.crestudentsinformationsystems.entity;

import java.io.Serializable;

public class StudentLoansEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentLoanId;

	private int studentId;

	private String dateOfLoan;

	private Double amountOfLoan;

	private String otherDetails;

	private StudentsEntity studentsEntity;

	public int getStudentLoanId() {
		return studentLoanId;
	}

	public void setStudentLoanId(int studentLoanId) {
		this.studentLoanId = studentLoanId;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getDateOfLoan() {
		return dateOfLoan;
	}

	public void setDateOfLoan(String dateOfLoan) {
		this.dateOfLoan = dateOfLoan;
	}

	public Double getAmountOfLoan() {
		return amountOfLoan;
	}

	public void setAmountOfLoan(Double amountOfLoan) {
		this.amountOfLoan = amountOfLoan;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public StudentsEntity getStudentsEntity() {
		return studentsEntity;
	}

	public void setStudentsEntity(StudentsEntity studentsEntity) {
		this.studentsEntity = studentsEntity;
	}

	@Override
	public String toString() {
		return "StudentLoansEntity{" +
			(studentLoanId != 0 ? "studentLoanId=" + studentLoanId + "," : "") +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(dateOfLoan != null ? " dateOfLoan=" + dateOfLoan + "," : "") +
			(amountOfLoan != null ? " amountOfLoan=" + amountOfLoan + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(studentsEntity != null ? " studentsEntity=" + studentsEntity + "," : "") +
			"}";
	}

}