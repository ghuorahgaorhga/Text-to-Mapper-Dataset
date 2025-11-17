package com.shopmembership.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BranchEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int branchId;

	private String name;

	private String openYear;

	private String addressRoad;

	private String city;

	private String membershipAmount;

	private ArrayList<MembershipRegisterBranchEntity> membershipRegisterBranchList;

	private ArrayList<PurchaseEntity> purchaseList;

	public int getBranchId() {
		return branchId;
	}

	public void setBranchId(int branchId) {
		this.branchId = branchId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getOpenYear() {
		return openYear;
	}

	public void setOpenYear(String openYear) {
		this.openYear = openYear;
	}

	public String getAddressRoad() {
		return addressRoad;
	}

	public void setAddressRoad(String addressRoad) {
		this.addressRoad = addressRoad;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getMembershipAmount() {
		return membershipAmount;
	}

	public void setMembershipAmount(String membershipAmount) {
		this.membershipAmount = membershipAmount;
	}

	public ArrayList<MembershipRegisterBranchEntity> getMembershipRegisterBranchList() {
		return membershipRegisterBranchList;
	}

	public void setMembershipRegisterBranchList(ArrayList<MembershipRegisterBranchEntity> membershipRegisterBranchList) {
		this.membershipRegisterBranchList = membershipRegisterBranchList;
	}

	public ArrayList<PurchaseEntity> getPurchaseList() {
		return purchaseList;
	}

	public void setPurchaseList(ArrayList<PurchaseEntity> purchaseList) {
		this.purchaseList = purchaseList;
	}

	@Override
	public String toString() {
		return "BranchEntity{" +
			(branchId != 0 ? "branchId=" + branchId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(openYear != null ? " openYear=" + openYear + "," : "") +
			(addressRoad != null ? " addressRoad=" + addressRoad + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(membershipAmount != null ? " membershipAmount=" + membershipAmount + "," : "") +
			(membershipRegisterBranchList != null ? " membershipRegisterBranchList=" + membershipRegisterBranchList + "," : "") +
			(purchaseList != null ? " purchaseList=" + purchaseList + "," : "") +
			"}";
	}

}