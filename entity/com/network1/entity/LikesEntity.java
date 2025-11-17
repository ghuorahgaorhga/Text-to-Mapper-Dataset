package com.network1.entity;

import java.io.Serializable;

public class LikesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentId;

	private int likedId;

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public int getLikedId() {
		return likedId;
	}

	public void setLikedId(int likedId) {
		this.likedId = likedId;
	}

	@Override
	public String toString() {
		return "LikesEntity{" +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(likedId != 0 ? "likedId=" + likedId + "," : "") +
			"}";
	}

}