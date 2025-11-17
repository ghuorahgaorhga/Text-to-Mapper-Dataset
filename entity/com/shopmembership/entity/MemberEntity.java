package com.shopmembership.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MemberEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int memberId;

	private String cardNumber;

	private String name;

	private String hometown;

	private int level;

	private MembershipRegisterBranchEntity membershipRegisterBranchEntity;

	private ArrayList<PurchaseEntity> purchaseList;

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	public String getCardNumber() {
		return cardNumber;
	}

	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getHometown() {
		return hometown;
	}

	public void setHometown(String hometown) {
		this.hometown = hometown;
	}

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	public MembershipRegisterBranchEntity getMembershipRegisterBranchEntity() {
		return membershipRegisterBranchEntity;
	}

	public void setMembershipRegisterBranchEntity(MembershipRegisterBranchEntity membershipRegisterBranchEntity) {
		this.membershipRegisterBranchEntity = membershipRegisterBranchEntity;
	}

	public ArrayList<PurchaseEntity> getPurchaseList() {
		return purchaseList;
	}

	public void setPurchaseList(ArrayList<PurchaseEntity> purchaseList) {
		this.purchaseList = purchaseList;
	}

	@Override
	public String toString() {
		return "MemberEntity{" +
			(memberId != 0 ? "memberId=" + memberId + "," : "") +
			(cardNumber != null ? " cardNumber=" + cardNumber + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(hometown != null ? " hometown=" + hometown + "," : "") +
			(level != 0 ? "level=" + level + "," : "") +
			(membershipRegisterBranchEntity != null ? " membershipRegisterBranchEntity=" + membershipRegisterBranchEntity + "," : "") +
			(purchaseList != null ? " purchaseList=" + purchaseList + "," : "") +
			"}";
	}

}