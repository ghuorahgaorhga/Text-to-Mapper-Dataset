package com.coffeeshop.entity;

import java.io.Serializable;

public class HappyHourMemberEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int hHId;

	private int memberId;

	private Double totalAmount;

	private MemberEntity memberEntity;

	public int getHHId() {
		return hHId;
	}

	public void setHHId(int hHId) {
		this.hHId = hHId;
	}

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public MemberEntity getMemberEntity() {
		return memberEntity;
	}

	public void setMemberEntity(MemberEntity memberEntity) {
		this.memberEntity = memberEntity;
	}

	@Override
	public String toString() {
		return "HappyHourMemberEntity{" +
			(hHId != 0 ? "hHId=" + hHId + "," : "") +
			(memberId != 0 ? "memberId=" + memberId + "," : "") +
			(totalAmount != null ? " totalAmount=" + totalAmount + "," : "") +
			(memberEntity != null ? " memberEntity=" + memberEntity + "," : "") +
			"}";
	}

}