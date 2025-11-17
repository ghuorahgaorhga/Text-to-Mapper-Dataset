package com.bbcchannels.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DirectorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int directorId;

	private String name;

	private int age;

	private ArrayList<ProgramEntity> programList;

	private DirectorAdminEntity directorAdminEntity;

	public int getDirectorId() {
		return directorId;
	}

	public void setDirectorId(int directorId) {
		this.directorId = directorId;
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

	public ArrayList<ProgramEntity> getProgramList() {
		return programList;
	}

	public void setProgramList(ArrayList<ProgramEntity> programList) {
		this.programList = programList;
	}

	public DirectorAdminEntity getDirectorAdminEntity() {
		return directorAdminEntity;
	}

	public void setDirectorAdminEntity(DirectorAdminEntity directorAdminEntity) {
		this.directorAdminEntity = directorAdminEntity;
	}

	@Override
	public String toString() {
		return "DirectorEntity{" +
			(directorId != 0 ? "directorId=" + directorId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(programList != null ? " programList=" + programList + "," : "") +
			(directorAdminEntity != null ? " directorAdminEntity=" + directorAdminEntity + "," : "") +
			"}";
	}

}