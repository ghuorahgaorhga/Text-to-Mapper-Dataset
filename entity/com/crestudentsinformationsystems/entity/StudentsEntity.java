package com.crestudentsinformationsystems.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StudentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentId;

	private String bioData;

	private String studentDetails;

	private ArrayList<TranscriptsEntity> transcriptsList;

	private ArrayList<BehaviourMonitoringEntity> behaviourMonitoringList;

	private StudentEventsEntity studentEventsEntity;

	private ArrayList<StudentLoansEntity> studentLoansList;

	private ArrayList<ClassesEntity> classesList;

	private ArrayList<StudentsAddressesEntity> studentsAddressesList;

	private ArrayList<DetentionEntity> detentionList;

	private ArrayList<AchievementsEntity> achievementsList;

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getBioData() {
		return bioData;
	}

	public void setBioData(String bioData) {
		this.bioData = bioData;
	}

	public String getStudentDetails() {
		return studentDetails;
	}

	public void setStudentDetails(String studentDetails) {
		this.studentDetails = studentDetails;
	}

	public ArrayList<TranscriptsEntity> getTranscriptsList() {
		return transcriptsList;
	}

	public void setTranscriptsList(ArrayList<TranscriptsEntity> transcriptsList) {
		this.transcriptsList = transcriptsList;
	}

	public ArrayList<BehaviourMonitoringEntity> getBehaviourMonitoringList() {
		return behaviourMonitoringList;
	}

	public void setBehaviourMonitoringList(ArrayList<BehaviourMonitoringEntity> behaviourMonitoringList) {
		this.behaviourMonitoringList = behaviourMonitoringList;
	}

	public StudentEventsEntity getStudentEventsEntity() {
		return studentEventsEntity;
	}

	public void setStudentEventsEntity(StudentEventsEntity studentEventsEntity) {
		this.studentEventsEntity = studentEventsEntity;
	}

	public ArrayList<StudentLoansEntity> getStudentLoansList() {
		return studentLoansList;
	}

	public void setStudentLoansList(ArrayList<StudentLoansEntity> studentLoansList) {
		this.studentLoansList = studentLoansList;
	}

	public ArrayList<ClassesEntity> getClassesList() {
		return classesList;
	}

	public void setClassesList(ArrayList<ClassesEntity> classesList) {
		this.classesList = classesList;
	}

	public ArrayList<StudentsAddressesEntity> getStudentsAddressesList() {
		return studentsAddressesList;
	}

	public void setStudentsAddressesList(ArrayList<StudentsAddressesEntity> studentsAddressesList) {
		this.studentsAddressesList = studentsAddressesList;
	}

	public ArrayList<DetentionEntity> getDetentionList() {
		return detentionList;
	}

	public void setDetentionList(ArrayList<DetentionEntity> detentionList) {
		this.detentionList = detentionList;
	}

	public ArrayList<AchievementsEntity> getAchievementsList() {
		return achievementsList;
	}

	public void setAchievementsList(ArrayList<AchievementsEntity> achievementsList) {
		this.achievementsList = achievementsList;
	}

	@Override
	public String toString() {
		return "StudentsEntity{" +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(bioData != null ? " bioData=" + bioData + "," : "") +
			(studentDetails != null ? " studentDetails=" + studentDetails + "," : "") +
			(transcriptsList != null ? " transcriptsList=" + transcriptsList + "," : "") +
			(behaviourMonitoringList != null ? " behaviourMonitoringList=" + behaviourMonitoringList + "," : "") +
			(studentEventsEntity != null ? " studentEventsEntity=" + studentEventsEntity + "," : "") +
			(studentLoansList != null ? " studentLoansList=" + studentLoansList + "," : "") +
			(classesList != null ? " classesList=" + classesList + "," : "") +
			(studentsAddressesList != null ? " studentsAddressesList=" + studentsAddressesList + "," : "") +
			(detentionList != null ? " detentionList=" + detentionList + "," : "") +
			(achievementsList != null ? " achievementsList=" + achievementsList + "," : "") +
			"}";
	}

}