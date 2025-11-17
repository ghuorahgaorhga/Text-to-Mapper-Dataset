package com.decorationcompetition.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CollegeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int collegeId;

	private String name;

	private String leaderName;

	private String collegeLocation;

	private ArrayList<MemberEntity> memberList;

	public int getCollegeId() {
		return collegeId;
	}

	public void setCollegeId(int collegeId) {
		this.collegeId = collegeId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLeaderName() {
		return leaderName;
	}

	public void setLeaderName(String leaderName) {
		this.leaderName = leaderName;
	}

	public String getCollegeLocation() {
		return collegeLocation;
	}

	public void setCollegeLocation(String collegeLocation) {
		this.collegeLocation = collegeLocation;
	}

	public ArrayList<MemberEntity> getMemberList() {
		return memberList;
	}

	public void setMemberList(ArrayList<MemberEntity> memberList) {
		this.memberList = memberList;
	}

	@Override
	public String toString() {
		return "CollegeEntity{" +
			(collegeId != 0 ? "collegeId=" + collegeId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(leaderName != null ? " leaderName=" + leaderName + "," : "") +
			(collegeLocation != null ? " collegeLocation=" + collegeLocation + "," : "") +
			(memberList != null ? " memberList=" + memberList + "," : "") +
			"}";
	}

}