package com.vehiclerent.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private int age;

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

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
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
		return "CustomersEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(membershipCredit != 0 ? "membershipCredit=" + membershipCredit + "," : "") +
			(rentingHistoryList != null ? " rentingHistoryList=" + rentingHistoryList + "," : "") +
			"}";
	}

}