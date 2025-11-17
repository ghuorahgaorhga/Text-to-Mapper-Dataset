package com.performanceattendance.entity;

import java.io.Serializable;

public class MemberAttendanceEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int memberId;

	private int performanceId;

	private int numOfPieces;

	private PerformanceEntity performanceEntity;

	private MemberEntity memberEntity;

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	public int getPerformanceId() {
		return performanceId;
	}

	public void setPerformanceId(int performanceId) {
		this.performanceId = performanceId;
	}

	public int getNumOfPieces() {
		return numOfPieces;
	}

	public void setNumOfPieces(int numOfPieces) {
		this.numOfPieces = numOfPieces;
	}

	public PerformanceEntity getPerformanceEntity() {
		return performanceEntity;
	}

	public void setPerformanceEntity(PerformanceEntity performanceEntity) {
		this.performanceEntity = performanceEntity;
	}

	public MemberEntity getMemberEntity() {
		return memberEntity;
	}

	public void setMemberEntity(MemberEntity memberEntity) {
		this.memberEntity = memberEntity;
	}

	@Override
	public String toString() {
		return "MemberAttendanceEntity{" +
			(memberId != 0 ? "memberId=" + memberId + "," : "") +
			(performanceId != 0 ? "performanceId=" + performanceId + "," : "") +
			(numOfPieces != 0 ? "numOfPieces=" + numOfPieces + "," : "") +
			(performanceEntity != null ? " performanceEntity=" + performanceEntity + "," : "") +
			(memberEntity != null ? " memberEntity=" + memberEntity + "," : "") +
			"}";
	}

}