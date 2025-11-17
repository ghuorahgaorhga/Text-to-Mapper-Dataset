package com.college2.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ClassroomEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String building;

	private String roomNumber;

	private Double capacity;

	private ArrayList<SectionEntity> sectionList;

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

	public Double getCapacity() {
		return capacity;
	}

	public void setCapacity(Double capacity) {
		this.capacity = capacity;
	}

	public ArrayList<SectionEntity> getSectionList() {
		return sectionList;
	}

	public void setSectionList(ArrayList<SectionEntity> sectionList) {
		this.sectionList = sectionList;
	}

	@Override
	public String toString() {
		return "ClassroomEntity{" +
			(building != null ? " building=" + building + "," : "") +
			(roomNumber != null ? " roomNumber=" + roomNumber + "," : "") +
			(capacity != null ? " capacity=" + capacity + "," : "") +
			(sectionList != null ? " sectionList=" + sectionList + "," : "") +
			"}";
	}

}