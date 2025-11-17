package com.college2.entity;

import java.io.Serializable;

public class TeachesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String iD;

	private String courseId;

	private String secId;

	private String semester;

	private Double year;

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

	@Override
	public String toString() {
		return "TeachesEntity{" +
			(iD != null ? " iD=" + iD + "," : "") +
			(courseId != null ? " courseId=" + courseId + "," : "") +
			(secId != null ? " secId=" + secId + "," : "") +
			(semester != null ? " semester=" + semester + "," : "") +
			(year != null ? " year=" + year + "," : "") +
			"}";
	}

}