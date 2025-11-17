package com.elearning.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CoursesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int courseId;

	private int authorId;

	private int subjectId;

	private String courseName;

	private String courseDescription;

	private SubjectsEntity subjectsEntity;

	private CourseAuthorsAndTutorsEntity courseAuthorsAndTutorsEntity;

	private ArrayList<StudentCourseEnrolmentEntity> studentCourseEnrolmentList;

	public int getCourseId() {
		return courseId;
	}

	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}

	public int getAuthorId() {
		return authorId;
	}

	public void setAuthorId(int authorId) {
		this.authorId = authorId;
	}

	public int getSubjectId() {
		return subjectId;
	}

	public void setSubjectId(int subjectId) {
		this.subjectId = subjectId;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public String getCourseDescription() {
		return courseDescription;
	}

	public void setCourseDescription(String courseDescription) {
		this.courseDescription = courseDescription;
	}

	public SubjectsEntity getSubjectsEntity() {
		return subjectsEntity;
	}

	public void setSubjectsEntity(SubjectsEntity subjectsEntity) {
		this.subjectsEntity = subjectsEntity;
	}

	public CourseAuthorsAndTutorsEntity getCourseAuthorsAndTutorsEntity() {
		return courseAuthorsAndTutorsEntity;
	}

	public void setCourseAuthorsAndTutorsEntity(CourseAuthorsAndTutorsEntity courseAuthorsAndTutorsEntity) {
		this.courseAuthorsAndTutorsEntity = courseAuthorsAndTutorsEntity;
	}

	public ArrayList<StudentCourseEnrolmentEntity> getStudentCourseEnrolmentList() {
		return studentCourseEnrolmentList;
	}

	public void setStudentCourseEnrolmentList(ArrayList<StudentCourseEnrolmentEntity> studentCourseEnrolmentList) {
		this.studentCourseEnrolmentList = studentCourseEnrolmentList;
	}

	@Override
	public String toString() {
		return "CoursesEntity{" +
			(courseId != 0 ? "courseId=" + courseId + "," : "") +
			(authorId != 0 ? "authorId=" + authorId + "," : "") +
			(subjectId != 0 ? "subjectId=" + subjectId + "," : "") +
			(courseName != null ? " courseName=" + courseName + "," : "") +
			(courseDescription != null ? " courseDescription=" + courseDescription + "," : "") +
			(subjectsEntity != null ? " subjectsEntity=" + subjectsEntity + "," : "") +
			(courseAuthorsAndTutorsEntity != null ? " courseAuthorsAndTutorsEntity=" + courseAuthorsAndTutorsEntity + "," : "") +
			(studentCourseEnrolmentList != null ? " studentCourseEnrolmentList=" + studentCourseEnrolmentList + "," : "") +
			"}";
	}

}