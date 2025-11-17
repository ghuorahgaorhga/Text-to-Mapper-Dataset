package com.crestudentsinformationsystems.entity;

import java.io.Serializable;

public class AchievementsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int achievementId;

	private String achievementTypeCode;

	private int studentId;

	private String dateAchievement;

	private String achievementDetails;

	private String otherDetails;

	private RefAchievementTypeEntity refAchievementTypeEntity;

	private StudentsEntity studentsEntity;

	public int getAchievementId() {
		return achievementId;
	}

	public void setAchievementId(int achievementId) {
		this.achievementId = achievementId;
	}

	public String getAchievementTypeCode() {
		return achievementTypeCode;
	}

	public void setAchievementTypeCode(String achievementTypeCode) {
		this.achievementTypeCode = achievementTypeCode;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getDateAchievement() {
		return dateAchievement;
	}

	public void setDateAchievement(String dateAchievement) {
		this.dateAchievement = dateAchievement;
	}

	public String getAchievementDetails() {
		return achievementDetails;
	}

	public void setAchievementDetails(String achievementDetails) {
		this.achievementDetails = achievementDetails;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public RefAchievementTypeEntity getRefAchievementTypeEntity() {
		return refAchievementTypeEntity;
	}

	public void setRefAchievementTypeEntity(RefAchievementTypeEntity refAchievementTypeEntity) {
		this.refAchievementTypeEntity = refAchievementTypeEntity;
	}

	public StudentsEntity getStudentsEntity() {
		return studentsEntity;
	}

	public void setStudentsEntity(StudentsEntity studentsEntity) {
		this.studentsEntity = studentsEntity;
	}

	@Override
	public String toString() {
		return "AchievementsEntity{" +
			(achievementId != 0 ? "achievementId=" + achievementId + "," : "") +
			(achievementTypeCode != null ? " achievementTypeCode=" + achievementTypeCode + "," : "") +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(dateAchievement != null ? " dateAchievement=" + dateAchievement + "," : "") +
			(achievementDetails != null ? " achievementDetails=" + achievementDetails + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(refAchievementTypeEntity != null ? " refAchievementTypeEntity=" + refAchievementTypeEntity + "," : "") +
			(studentsEntity != null ? " studentsEntity=" + studentsEntity + "," : "") +
			"}";
	}

}