package com.college2.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class SectionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String courseId;

	private String secId;

	private String semester;

	private Double year;

	private String building;

	private String roomNumber;

	private String timeSlotId;

	private ClassroomEntity classroomEntity;

	private CourseEntity courseEntity;

	private ArrayList<InstructorEntity> instructorList;

	private ArrayList<TakesEntity> takesList;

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

	public String getBuilding() {
		return building;
	}

	public void setBuilding(String building) {
		this.building = building;
	}

	public String getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(String roomNumber) {
		this.roomNumber = roomNumber;
	}

	public String getTimeSlotId() {
		return timeSlotId;
	}

	public void setTimeSlotId(String timeSlotId) {
		this.timeSlotId = timeSlotId;
	}

	public ClassroomEntity getClassroomEntity() {
		return classroomEntity;
	}

	public void setClassroomEntity(ClassroomEntity classroomEntity) {
		this.classroomEntity = classroomEntity;
	}

	public CourseEntity getCourseEntity() {
		return courseEntity;
	}

	public void setCourseEntity(CourseEntity courseEntity) {
		this.courseEntity = courseEntity;
	}

	public ArrayList<InstructorEntity> getInstructorList() {
		return instructorList;
	}

	public void setInstructorList(ArrayList<InstructorEntity> instructorList) {
		this.instructorList = instructorList;
	}

	public ArrayList<TakesEntity> getTakesList() {
		return takesList;
	}

	public void setTakesList(ArrayList<TakesEntity> takesList) {
		this.takesList = takesList;
	}

	@Override
	public String toString() {
		return "SectionEntity{" +
			(courseId != null ? " courseId=" + courseId + "," : "") +
			(secId != null ? " secId=" + secId + "," : "") +
			(semester != null ? " semester=" + semester + "," : "") +
			(year != null ? " year=" + year + "," : "") +
			(building != null ? " building=" + building + "," : "") +
			(roomNumber != null ? " roomNumber=" + roomNumber + "," : "") +
			(timeSlotId != null ? " timeSlotId=" + timeSlotId + "," : "") +
			(classroomEntity != null ? " classroomEntity=" + classroomEntity + "," : "") +
			(courseEntity != null ? " courseEntity=" + courseEntity + "," : "") +
			(instructorList != null ? " instructorList=" + instructorList + "," : "") +
			(takesList != null ? " takesList=" + takesList + "," : "") +
			"}";
	}

}