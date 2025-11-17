package com.onlineexams.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StudentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentId;

	private String firstName;

	private String middleName;

	private String lastName;

	private String genderMfu;

	private String studentAddress;

	private String emailAdress;

	private String cellMobilePhone;

	private String homePhone;

	private ArrayList<StudentAnswersEntity> studentAnswersList;

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getGenderMfu() {
		return genderMfu;
	}

	public void setGenderMfu(String genderMfu) {
		this.genderMfu = genderMfu;
	}

	public String getStudentAddress() {
		return studentAddress;
	}

	public void setStudentAddress(String studentAddress) {
		this.studentAddress = studentAddress;
	}

	public String getEmailAdress() {
		return emailAdress;
	}

	public void setEmailAdress(String emailAdress) {
		this.emailAdress = emailAdress;
	}

	public String getCellMobilePhone() {
		return cellMobilePhone;
	}

	public void setCellMobilePhone(String cellMobilePhone) {
		this.cellMobilePhone = cellMobilePhone;
	}

	public String getHomePhone() {
		return homePhone;
	}

	public void setHomePhone(String homePhone) {
		this.homePhone = homePhone;
	}

	public ArrayList<StudentAnswersEntity> getStudentAnswersList() {
		return studentAnswersList;
	}

	public void setStudentAnswersList(ArrayList<StudentAnswersEntity> studentAnswersList) {
		this.studentAnswersList = studentAnswersList;
	}

	@Override
	public String toString() {
		return "StudentsEntity{" +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(middleName != null ? " middleName=" + middleName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(genderMfu != null ? " genderMfu=" + genderMfu + "," : "") +
			(studentAddress != null ? " studentAddress=" + studentAddress + "," : "") +
			(emailAdress != null ? " emailAdress=" + emailAdress + "," : "") +
			(cellMobilePhone != null ? " cellMobilePhone=" + cellMobilePhone + "," : "") +
			(homePhone != null ? " homePhone=" + homePhone + "," : "") +
			(studentAnswersList != null ? " studentAnswersList=" + studentAnswersList + "," : "") +
			"}";
	}

}