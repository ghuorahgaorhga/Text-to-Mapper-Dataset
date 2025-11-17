package com.dorm1.entity;

import java.io.Serializable;

public class LivesInEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stuid;

	private int dormid;

	private int roomNumber;

	private DormEntity dormEntity;

	private StudentEntity studentEntity;

	public int getStuid() {
		return stuid;
	}

	public void setStuid(int stuid) {
		this.stuid = stuid;
	}

	public int getDormid() {
		return dormid;
	}

	public void setDormid(int dormid) {
		this.dormid = dormid;
	}

	public int getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(int roomNumber) {
		this.roomNumber = roomNumber;
	}

	public DormEntity getDormEntity() {
		return dormEntity;
	}

	public void setDormEntity(DormEntity dormEntity) {
		this.dormEntity = dormEntity;
	}

	public StudentEntity getStudentEntity() {
		return studentEntity;
	}

	public void setStudentEntity(StudentEntity studentEntity) {
		this.studentEntity = studentEntity;
	}

	@Override
	public String toString() {
		return "LivesInEntity{" +
			(stuid != 0 ? "stuid=" + stuid + "," : "") +
			(dormid != 0 ? "dormid=" + dormid + "," : "") +
			(roomNumber != 0 ? "roomNumber=" + roomNumber + "," : "") +
			(dormEntity != null ? " dormEntity=" + dormEntity + "," : "") +
			(studentEntity != null ? " studentEntity=" + studentEntity + "," : "") +
			"}";
	}

}