package com.universityrank.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class UniversityEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int universityId;

	private String universityName;

	private String city;

	private String state;

	private String teamName;

	private String affiliation;

	private int enrollment;

	private String homeConference;

	private OverallRankingEntity overallRankingEntity;

	private ArrayList<MajorRankingEntity> majorRankingList;

	public int getUniversityId() {
		return universityId;
	}

	public void setUniversityId(int universityId) {
		this.universityId = universityId;
	}

	public String getUniversityName() {
		return universityName;
	}

	public void setUniversityName(String universityName) {
		this.universityName = universityName;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getTeamName() {
		return teamName;
	}

	public void setTeamName(String teamName) {
		this.teamName = teamName;
	}

	public String getAffiliation() {
		return affiliation;
	}

	public void setAffiliation(String affiliation) {
		this.affiliation = affiliation;
	}

	public int getEnrollment() {
		return enrollment;
	}

	public void setEnrollment(int enrollment) {
		this.enrollment = enrollment;
	}

	public String getHomeConference() {
		return homeConference;
	}

	public void setHomeConference(String homeConference) {
		this.homeConference = homeConference;
	}

	public OverallRankingEntity getOverallRankingEntity() {
		return overallRankingEntity;
	}

	public void setOverallRankingEntity(OverallRankingEntity overallRankingEntity) {
		this.overallRankingEntity = overallRankingEntity;
	}

	public ArrayList<MajorRankingEntity> getMajorRankingList() {
		return majorRankingList;
	}

	public void setMajorRankingList(ArrayList<MajorRankingEntity> majorRankingList) {
		this.majorRankingList = majorRankingList;
	}

	@Override
	public String toString() {
		return "UniversityEntity{" +
			(universityId != 0 ? "universityId=" + universityId + "," : "") +
			(universityName != null ? " universityName=" + universityName + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(teamName != null ? " teamName=" + teamName + "," : "") +
			(affiliation != null ? " affiliation=" + affiliation + "," : "") +
			(enrollment != 0 ? "enrollment=" + enrollment + "," : "") +
			(homeConference != null ? " homeConference=" + homeConference + "," : "") +
			(overallRankingEntity != null ? " overallRankingEntity=" + overallRankingEntity + "," : "") +
			(majorRankingList != null ? " majorRankingList=" + majorRankingList + "," : "") +
			"}";
	}

}