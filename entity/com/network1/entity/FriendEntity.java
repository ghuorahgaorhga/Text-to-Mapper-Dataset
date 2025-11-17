package com.network1.entity;

import java.io.Serializable;

public class FriendEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentId;

	private int friendId;

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public int getFriendId() {
		return friendId;
	}

	public void setFriendId(int friendId) {
		this.friendId = friendId;
	}

	@Override
	public String toString() {
		return "FriendEntity{" +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(friendId != 0 ? "friendId=" + friendId + "," : "") +
			"}";
	}

}