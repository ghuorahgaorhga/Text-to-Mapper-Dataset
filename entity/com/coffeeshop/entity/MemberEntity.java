package com.coffeeshop.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MemberEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int memberId;

	private String name;

	private String membershipCard;

	private int age;

	private int timeOfPurchase;

	private int levelOfMembership;

	private String address;

	private ArrayList<HappyHourMemberEntity> happyHourMemberList;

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

	public String getMembershipCard() {
		return membershipCard;
	}

	public void setMembershipCard(String membershipCard) {
		this.membershipCard = membershipCard;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getTimeOfPurchase() {
		return timeOfPurchase;
	}

	public void setTimeOfPurchase(int timeOfPurchase) {
		this.timeOfPurchase = timeOfPurchase;
	}

	public int getLevelOfMembership() {
		return levelOfMembership;
	}

	public void setLevelOfMembership(int levelOfMembership) {
		this.levelOfMembership = levelOfMembership;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public ArrayList<HappyHourMemberEntity> getHappyHourMemberList() {
		return happyHourMemberList;
	}

	public void setHappyHourMemberList(ArrayList<HappyHourMemberEntity> happyHourMemberList) {
		this.happyHourMemberList = happyHourMemberList;
	}

	@Override
	public String toString() {
		return "MemberEntity{" +
			(memberId != 0 ? "memberId=" + memberId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(membershipCard != null ? " membershipCard=" + membershipCard + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(timeOfPurchase != 0 ? "timeOfPurchase=" + timeOfPurchase + "," : "") +
			(levelOfMembership != 0 ? "levelOfMembership=" + levelOfMembership + "," : "") +
			(address != null ? " address=" + address + "," : "") +
			(happyHourMemberList != null ? " happyHourMemberList=" + happyHourMemberList + "," : "") +
			"}";
	}

}