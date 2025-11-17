package com.college2.entity;

import java.io.Serializable;

public class TakesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String iD;

	private String courseId;

	private String secId;

	private String semester;

	private Double year;

	private String grade;

	private StudentEntity studentEntity;

	private SectionEntity sectionEntity;

	public String getID() {
		return iD;
	}

	public void setID(String iD) {
		this.iD = iD;
	}

	public String getCourseId() {
		return courseId;
	}

	public void setCourseId(String courseId) {
		this.courseId = courseId;
	}

	public String getSecId() {
		return secId;
	}

	public void setSecId(String secId) {
		this.secId = secId;
	}

	public String getSemester() {
		return semester;
	}

	public void setSemester(String semester) {
		this.semester = semester;
	}

	public Double getYear() {
		return year;
	}

	public void setYear(Double year) {
		this.year = year;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public StudentEntity getStudentEntity() {
		return studentEntity;
	}

	public void setStudentEntity(StudentEntity studentEntity) {
		this.studentEntity = studentEntity;
	}

	public SectionEntity getSectionEntity() {
		return sectionEntity;
	}

	public void setSectionEntity(SectionEntity sectionEntity) {
		this.sectionEntity = sectionEntity;
	}

	@Override
	public String toString() {
		return "TakesEntity{" +
			(iD != null ? " iD=" + iD + "," : "") +
			(courseId != null ? " courseId=" + courseId + "," : "") +
			(secId != null ? " secId=" + secId + "," : "") +
			(semester != null ? " semester=" + semester + "," : "") +
			(year != null ? " year=" + year + "," : "") +
			(grade != null ? " grade=" + grade + "," : "") +
			(studentEntity != null ? " studentEntity=" + studentEntity + "," : "") +
			(sectionEntity != null ? " sectionEntity=" + sectionEntity + "," : "") +
			"}";
	}

}