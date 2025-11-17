package com.shopmembership.entity;

import java.io.Serializable;

public class PurchaseEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int memberId;

	private String branchId;

	private String year;

	private Double totalPounds;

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

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public Double getTotalPounds() {
		return totalPounds;
	}

	public void setTotalPounds(Double totalPounds) {
		this.totalPounds = totalPounds;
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
		return "PurchaseEntity{" +
			(memberId != 0 ? "memberId=" + memberId + "," : "") +
			(branchId != null ? " branchId=" + branchId + "," : "") +
			(year != null ? " year=" + year + "," : "") +
			(totalPounds != null ? " totalPounds=" + totalPounds + "," : "") +
			(branchEntity != null ? " branchEntity=" + branchEntity + "," : "") +
			(memberEntity != null ? " memberEntity=" + memberEntity + "," : "") +
			"}";
	}

}