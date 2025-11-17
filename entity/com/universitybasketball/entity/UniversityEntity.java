package com.universitybasketball.entity;

import java.io.Serializable;

public class UniversityEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int schoolId;

	private String school;

	private String location;

	private Double founded;

	private String affiliation;

	private Double enrollment;

	private String nickname;

	private String primaryConference;

	private BasketballMatchEntity basketballMatchEntity;

	public int getSchoolId() {
		return schoolId;
	}

	public void setSchoolId(int schoolId) {
		this.schoolId = schoolId;
	}

	public String getSchool() {
		return school;
	}

	public void setSchool(String school) {
		this.school = school;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public Double getFounded() {
		return founded;
	}

	public void setFounded(Double founded) {
		this.founded = founded;
	}

	public String getAffiliation() {
		return affiliation;
	}

	public void setAffiliation(String affiliation) {
		this.affiliation = affiliation;
	}

	public Double getEnrollment() {
		return enrollment;
	}

	public void setEnrollment(Double enrollment) {
		this.enrollment = enrollment;
	}

	public String getNickname() {
		return nickname;
	}

	public void setNickname(String nickname) {
		this.nickname = nickname;
	}

	public String getPrimaryConference() {
		return primaryConference;
	}

	public void setPrimaryConference(String primaryConference) {
		this.primaryConference = primaryConference;
	}

	public BasketballMatchEntity getBasketballMatchEntity() {
		return basketballMatchEntity;
	}

	public void setBasketballMatchEntity(BasketballMatchEntity basketballMatchEntity) {
		this.basketballMatchEntity = basketballMatchEntity;
	}

	@Override
	public String toString() {
		return "UniversityEntity{" +
			(schoolId != 0 ? "schoolId=" + schoolId + "," : "") +
			(school != null ? " school=" + school + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(founded != null ? " founded=" + founded + "," : "") +
			(affiliation != null ? " affiliation=" + affiliation + "," : "") +
			(enrollment != null ? " enrollment=" + enrollment + "," : "") +
			(nickname != null ? " nickname=" + nickname + "," : "") +
			(primaryConference != null ? " primaryConference=" + primaryConference + "," : "") +
			(basketballMatchEntity != null ? " basketballMatchEntity=" + basketballMatchEntity + "," : "") +
			"}";
	}

}