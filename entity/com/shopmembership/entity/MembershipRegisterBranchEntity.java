package com.shopmembership.entity;

import java.io.Serializable;

public class MembershipRegisterBranchEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int memberId;

	private String branchId;

	private String registerYear;

	private BranchEntity branchEntity;

	private MemberEntity memberEntity;

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	public String getBranchId() {
		return branchId;
	}

	public void setBranchId(String branchId) {
		this.branchId = branchId;
	}

	public String getRegisterYear() {
		return registerYear;
	}

	public void setRegisterYear(String registerYear) {
		this.registerYear = registerYear;
	}

	public BranchEntity getBranchEntity() {
		return branchEntity;
	}

	public void setBranchEntity(BranchEntity branchEntity) {
		this.branchEntity = branchEntity;
	}

	public MemberEntity getMemberEntity() {
		return memberEntity;
	}

	public void setMemberEntity(MemberEntity memberEntity) {
		this.memberEntity = memberEntity;
	}

	@Override
	public String toString() {
		return "MembershipRegisterBranchEntity{" +
			(memberId != 0 ? "memberId=" + memberId + "," : "") +
			(branchId != null ? " branchId=" + branchId + "," : "") +
			(registerYear != null ? " registerYear=" + registerYear + "," : "") +
			(branchEntity != null ? " branchEntity=" + branchEntity + "," : "") +
			(memberEntity != null ? " memberEntity=" + memberEntity + "," : "") +
			"}";
	}

}