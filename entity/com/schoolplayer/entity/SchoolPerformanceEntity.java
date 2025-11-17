package com.schoolplayer.entity;

import java.io.Serializable;

public class SchoolPerformanceEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int schoolId;

	private String schoolYear;

	private String classA;

	private String classAa;

	private SchoolEntity schoolEntity;

	public int getSchoolId() {
		return schoolId;
	}

	public void setSchoolId(int schoolId) {
		this.schoolId = schoolId;
	}

	public String getSchoolYear() {
		return schoolYear;
	}

	public void setSchoolYear(String schoolYear) {
		this.schoolYear = schoolYear;
	}

	public String getClassA() {
		return classA;
	}

	public void setClassA(String classA) {
		this.classA = classA;
	}

	public String getClassAa() {
		return classAa;
	}

	public void setClassAa(String classAa) {
		this.classAa = classAa;
	}

	public SchoolEntity getSchoolEntity() {
		return schoolEntity;
	}

	public void setSchoolEntity(SchoolEntity schoolEntity) {
		this.schoolEntity = schoolEntity;
	}

	@Override
	public String toString() {
		return "SchoolPerformanceEntity{" +
			(schoolId != 0 ? "schoolId=" + schoolId + "," : "") +
			(schoolYear != null ? " schoolYear=" + schoolYear + "," : "") +
			(classA != null ? " classA=" + classA + "," : "") +
			(classAa != null ? " classAa=" + classAa + "," : "") +
			(schoolEntity != null ? " schoolEntity=" + schoolEntity + "," : "") +
			"}";
	}

}