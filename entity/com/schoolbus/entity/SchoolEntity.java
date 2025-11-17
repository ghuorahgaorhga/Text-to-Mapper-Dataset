package com.schoolbus.entity;

import java.io.Serializable;

public class SchoolEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int schoolId;

	private String grade;

	private String school;

	private String location;

	private String type;

	private SchoolBusEntity schoolBusEntity;

	public int getSchoolId() {
		return schoolId;
	}

	public void setSchoolId(int schoolId) {
		this.schoolId = schoolId;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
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

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public SchoolBusEntity getSchoolBusEntity() {
		return schoolBusEntity;
	}

	public void setSchoolBusEntity(SchoolBusEntity schoolBusEntity) {
		this.schoolBusEntity = schoolBusEntity;
	}

	@Override
	public String toString() {
		return "SchoolEntity{" +
			(schoolId != 0 ? "schoolId=" + schoolId + "," : "") +
			(grade != null ? " grade=" + grade + "," : "") +
			(school != null ? " school=" + school + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(type != null ? " type=" + type + "," : "") +
			(schoolBusEntity != null ? " schoolBusEntity=" + schoolBusEntity + "," : "") +
			"}";
	}

}