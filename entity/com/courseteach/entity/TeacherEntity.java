package com.courseteach.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TeacherEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int teacherId;

	private String name;

	private String age;

	private String hometown;

	private ArrayList<CourseArrangeEntity> courseArrangeList;

	public int getTeacherId() {
		return teacherId;
	}

	public void setTeacherId(int teacherId) {
		this.teacherId = teacherId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public String getHometown() {
		return hometown;
	}

	public void setHometown(String hometown) {
		this.hometown = hometown;
	}

	public ArrayList<CourseArrangeEntity> getCourseArrangeList() {
		return courseArrangeList;
	}

	public void setCourseArrangeList(ArrayList<CourseArrangeEntity> courseArrangeList) {
		this.courseArrangeList = courseArrangeList;
	}

	@Override
	public String toString() {
		return "TeacherEntity{" +
			(teacherId != 0 ? "teacherId=" + teacherId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(age != null ? " age=" + age + "," : "") +
			(hometown != null ? " hometown=" + hometown + "," : "") +
			(courseArrangeList != null ? " courseArrangeList=" + courseArrangeList + "," : "") +
			"}";
	}

}