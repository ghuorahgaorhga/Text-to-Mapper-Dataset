package com.conference.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StaffEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int staffId;

	private String name;

	private int age;

	private String nationality;

	private int institutionId;

	private InstitutionEntity institutionEntity;

	private ArrayList<ConferenceParticipationEntity> conferenceParticipationList;

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public int getInstitutionId() {
		return institutionId;
	}

	public void setInstitutionId(int institutionId) {
		this.institutionId = institutionId;
	}

	public InstitutionEntity getInstitutionEntity() {
		return institutionEntity;
	}

	public void setInstitutionEntity(InstitutionEntity institutionEntity) {
		this.institutionEntity = institutionEntity;
	}

	public ArrayList<ConferenceParticipationEntity> getConferenceParticipationList() {
		return conferenceParticipationList;
	}

	public void setConferenceParticipationList(ArrayList<ConferenceParticipationEntity> conferenceParticipationList) {
		this.conferenceParticipationList = conferenceParticipationList;
	}

	@Override
	public String toString() {
		return "StaffEntity{" +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(institutionId != 0 ? "institutionId=" + institutionId + "," : "") +
			(institutionEntity != null ? " institutionEntity=" + institutionEntity + "," : "") +
			(conferenceParticipationList != null ? " conferenceParticipationList=" + conferenceParticipationList + "," : "") +
			"}";
	}

}