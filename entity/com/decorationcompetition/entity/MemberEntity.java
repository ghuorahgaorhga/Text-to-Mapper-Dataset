package com.decorationcompetition.entity;

import java.io.Serializable;

public class MemberEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int memberId;

	private String name;

	private String country;

	private int collegeId;

	private CollegeEntity collegeEntity;

	private RoundEntity roundEntity;

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public int getCollegeId() {
		return collegeId;
	}

	public void setCollegeId(int collegeId) {
		this.collegeId = collegeId;
	}

	public CollegeEntity getCollegeEntity() {
		return collegeEntity;
	}

	public void setCollegeEntity(CollegeEntity collegeEntity) {
		this.collegeEntity = collegeEntity;
	}

	public RoundEntity getRoundEntity() {
		return roundEntity;
	}

	public void setRoundEntity(RoundEntity roundEntity) {
		this.roundEntity = roundEntity;
	}

	@Override
	public String toString() {
		return "MemberEntity{" +
			(memberId != 0 ? "memberId=" + memberId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(collegeId != 0 ? "collegeId=" + collegeId + "," : "") +
			(collegeEntity != null ? " collegeEntity=" + collegeEntity + "," : "") +
			(roundEntity != null ? " roundEntity=" + roundEntity + "," : "") +
			"}";
	}

}