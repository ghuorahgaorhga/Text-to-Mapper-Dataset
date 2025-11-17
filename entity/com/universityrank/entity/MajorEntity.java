package com.universityrank.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MajorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int majorId;

	private String majorName;

	private int majorCode;

	private ArrayList<MajorRankingEntity> majorRankingList;

	public int getMajorId() {
		return majorId;
	}

	public void setMajorId(int majorId) {
		this.majorId = majorId;
	}

	public String getMajorName() {
		return majorName;
	}

	public void setMajorName(String majorName) {
		this.majorName = majorName;
	}

	public int getMajorCode() {
		return majorCode;
	}

	public void setMajorCode(int majorCode) {
		this.majorCode = majorCode;
	}

	public ArrayList<MajorRankingEntity> getMajorRankingList() {
		return majorRankingList;
	}

	public void setMajorRankingList(ArrayList<MajorRankingEntity> majorRankingList) {
		this.majorRankingList = majorRankingList;
	}

	@Override
	public String toString() {
		return "MajorEntity{" +
			(majorId != 0 ? "majorId=" + majorId + "," : "") +
			(majorName != null ? " majorName=" + majorName + "," : "") +
			(majorCode != 0 ? "majorCode=" + majorCode + "," : "") +
			(majorRankingList != null ? " majorRankingList=" + majorRankingList + "," : "") +
			"}";
	}

}