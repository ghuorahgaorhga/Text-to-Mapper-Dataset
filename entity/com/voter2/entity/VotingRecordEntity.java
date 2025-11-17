package com.voter2.entity;

import java.io.Serializable;

public class VotingRecordEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stuID;

	private String registrationDate;

	private String electionCycle;

	private int presidentVote;

	private int vicePresidentVote;

	private int secretaryVote;

	private int treasurerVote;

	private int classPresidentVote;

	private int classSenatorVote;

	private StudentEntity studentEntity;

	public int getStuID() {
		return stuID;
	}

	public void setStuID(int stuID) {
		this.stuID = stuID;
	}

	public String getRegistrationDate() {
		return registrationDate;
	}

	public void setRegistrationDate(String registrationDate) {
		this.registrationDate = registrationDate;
	}

	public String getElectionCycle() {
		return electionCycle;
	}

	public void setElectionCycle(String electionCycle) {
		this.electionCycle = electionCycle;
	}

	public int getPresidentVote() {
		return presidentVote;
	}

	public void setPresidentVote(int presidentVote) {
		this.presidentVote = presidentVote;
	}

	public int getVicePresidentVote() {
		return vicePresidentVote;
	}

	public void setVicePresidentVote(int vicePresidentVote) {
		this.vicePresidentVote = vicePresidentVote;
	}

	public int getSecretaryVote() {
		return secretaryVote;
	}

	public void setSecretaryVote(int secretaryVote) {
		this.secretaryVote = secretaryVote;
	}

	public int getTreasurerVote() {
		return treasurerVote;
	}

	public void setTreasurerVote(int treasurerVote) {
		this.treasurerVote = treasurerVote;
	}

	public int getClassPresidentVote() {
		return classPresidentVote;
	}

	public void setClassPresidentVote(int classPresidentVote) {
		this.classPresidentVote = classPresidentVote;
	}

	public int getClassSenatorVote() {
		return classSenatorVote;
	}

	public void setClassSenatorVote(int classSenatorVote) {
		this.classSenatorVote = classSenatorVote;
	}

	public StudentEntity getStudentEntity() {
		return studentEntity;
	}

	public void setStudentEntity(StudentEntity studentEntity) {
		this.studentEntity = studentEntity;
	}

	@Override
	public String toString() {
		return "VotingRecordEntity{" +
			(stuID != 0 ? "stuID=" + stuID + "," : "") +
			(registrationDate != null ? " registrationDate=" + registrationDate + "," : "") +
			(electionCycle != null ? " electionCycle=" + electionCycle + "," : "") +
			(presidentVote != 0 ? "presidentVote=" + presidentVote + "," : "") +
			(vicePresidentVote != 0 ? "vicePresidentVote=" + vicePresidentVote + "," : "") +
			(secretaryVote != 0 ? "secretaryVote=" + secretaryVote + "," : "") +
			(treasurerVote != 0 ? "treasurerVote=" + treasurerVote + "," : "") +
			(classPresidentVote != 0 ? "classPresidentVote=" + classPresidentVote + "," : "") +
			(classSenatorVote != 0 ? "classSenatorVote=" + classSenatorVote + "," : "") +
			(studentEntity != null ? " studentEntity=" + studentEntity + "," : "") +
			"}";
	}

}