package com.club1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ClubEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int clubID;

	private String clubName;

	private String clubDesc;

	private String clubLocation;

	private ArrayList<MemberOfClubEntity> memberOfClubList;

	public int getClubID() {
		return clubID;
	}

	public void setClubID(int clubID) {
		this.clubID = clubID;
	}

	public String getClubName() {
		return clubName;
	}

	public void setClubName(String clubName) {
		this.clubName = clubName;
	}

	public String getClubDesc() {
		return clubDesc;
	}

	public void setClubDesc(String clubDesc) {
		this.clubDesc = clubDesc;
	}

	public String getClubLocation() {
		return clubLocation;
	}

	public void setClubLocation(String clubLocation) {
		this.clubLocation = clubLocation;
	}

	public ArrayList<MemberOfClubEntity> getMemberOfClubList() {
		return memberOfClubList;
	}

	public void setMemberOfClubList(ArrayList<MemberOfClubEntity> memberOfClubList) {
		this.memberOfClubList = memberOfClubList;
	}

	@Override
	public String toString() {
		return "ClubEntity{" +
			(clubID != 0 ? "clubID=" + clubID + "," : "") +
			(clubName != null ? " clubName=" + clubName + "," : "") +
			(clubDesc != null ? " clubDesc=" + clubDesc + "," : "") +
			(clubLocation != null ? " clubLocation=" + clubLocation + "," : "") +
			(memberOfClubList != null ? " memberOfClubList=" + memberOfClubList + "," : "") +
			"}";
	}

}