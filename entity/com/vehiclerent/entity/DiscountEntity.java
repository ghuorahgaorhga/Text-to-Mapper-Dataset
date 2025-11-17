package com.vehiclerent.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DiscountEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private int membershipCredit;

	private ArrayList<RentingHistoryEntity> rentingHistoryList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getMembershipCredit() {
		return membershipCredit;
	}

	public void setMembershipCredit(int membershipCredit) {
		this.membershipCredit = membershipCredit;
	}

	public ArrayList<RentingHistoryEntity> getRentingHistoryList() {
		return rentingHistoryList;
	}

	public void setRentingHistoryList(ArrayList<RentingHistoryEntity> rentingHistoryList) {
		this.rentingHistoryList = rentingHistoryList;
	}

	@Override
	public String toString() {
		return "DiscountEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(membershipCredit != 0 ? "membershipCredit=" + membershipCredit + "," : "") +
			(rentingHistoryList != null ? " rentingHistoryList=" + rentingHistoryList + "," : "") +
			"}";
	}

}