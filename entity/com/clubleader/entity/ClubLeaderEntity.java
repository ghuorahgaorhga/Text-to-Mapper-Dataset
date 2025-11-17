package com.clubleader.entity;

import java.io.Serializable;

public class ClubLeaderEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int clubId;

	private int memberId;

	private String yearJoin;

	private MemberEntity memberEntity;

	private ClubEntity clubEntity;

	public int getClubId() {
		return clubId;
	}

	public void setClubId(int clubId) {
		this.clubId = clubId;
	}

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	public String getYearJoin() {
		return yearJoin;
	}

	public void setYearJoin(String yearJoin) {
		this.yearJoin = yearJoin;
	}

	public MemberEntity getMemberEntity() {
		return memberEntity;
	}

	public void setMemberEntity(MemberEntity memberEntity) {
		this.memberEntity = memberEntity;
	}

	public ClubEntity getClubEntity() {
		return clubEntity;
	}

	public void setClubEntity(ClubEntity clubEntity) {
		this.clubEntity = clubEntity;
	}

	@Override
	public String toString() {
		return "ClubLeaderEntity{" +
			(clubId != 0 ? "clubId=" + clubId + "," : "") +
			(memberId != 0 ? "memberId=" + memberId + "," : "") +
			(yearJoin != null ? " yearJoin=" + yearJoin + "," : "") +
			(memberEntity != null ? " memberEntity=" + memberEntity + "," : "") +
			(clubEntity != null ? " clubEntity=" + clubEntity + "," : "") +
			"}";
	}

}