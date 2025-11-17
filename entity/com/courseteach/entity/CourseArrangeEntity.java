package com.courseteach.entity;

import java.io.Serializable;

public class CourseArrangeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int courseId;

	private int teacherId;

	private int grade;

	private TeacherEntity teacherEntity;

	private CourseEntity courseEntity;

	public int getCourseId() {
		return courseId;
	}

	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}

	public int getTeacherId() {
		return teacherId;
	}

	public void setTeacherId(int teacherId) {
		this.teacherId = teacherId;
	}

	public int getGrade() {
		return grade;
	}

	public void setGrade(int grade) {
		this.grade = grade;
	}

	public TeacherEntity getTeacherEntity() {
		return teacherEntity;
	}

	public void setTeacherEntity(TeacherEntity teacherEntity) {
		this.teacherEntity = teacherEntity;
	}

	public CourseEntity getCourseEntity() {
		return courseEntity;
	}

	public void setCourseEntity(CourseEntity courseEntity) {
		this.courseEntity = courseEntity;
	}

	@Override
	public String toString() {
		return "CourseArrangeEntity{" +
			(courseId != 0 ? "courseId=" + courseId + "," : "") +
			(teacherId != 0 ? "teacherId=" + teacherId + "," : "") +
			(grade != 0 ? "grade=" + grade + "," : "") +
			(teacherEntity != null ? " teacherEntity=" + teacherEntity + "," : "") +
			(courseEntity != null ? " courseEntity=" + courseEntity + "," : "") +
			"}";
	}

}