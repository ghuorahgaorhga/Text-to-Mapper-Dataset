package com.college2.entity;

import java.io.Serializable;

public class PrereqEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String courseId;

	private String prereqId;

	public String getCourseId() {
		return courseId;
	}

	public void setCourseId(String courseId) {
		this.courseId = courseId;
	}

	public String getPrereqId() {
		return prereqId;
	}

	public void setPrereqId(String prereqId) {
		this.prereqId = prereqId;
	}

	@Override
	public String toString() {
		return "PrereqEntity{" +
			(courseId != null ? " courseId=" + courseId + "," : "") +
			(prereqId != null ? " prereqId=" + prereqId + "," : "") +
			"}";
	}

}