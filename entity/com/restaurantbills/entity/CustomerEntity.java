package com.restaurantbills.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String name;

	private String nationality;

	private Double cardCredit;

	private int levelOfMembership;

	private ArrayList<CustomerOrderEntity> customerOrderList;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public Double getCardCredit() {
		return cardCredit;
	}

	public void setCardCredit(Double cardCredit) {
		this.cardCredit = cardCredit;
	}

	public int getLevelOfMembership() {
		return levelOfMembership;
	}

	public void setLevelOfMembership(int levelOfMembership) {
		this.levelOfMembership = levelOfMembership;
	}

	public ArrayList<CustomerOrderEntity> getCustomerOrderList() {
		return customerOrderList;
	}

	public void setCustomerOrderList(ArrayList<CustomerOrderEntity> customerOrderList) {
		this.customerOrderList = customerOrderList;
	}

	@Override
	public String toString() {
		return "CustomerEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(cardCredit != null ? " cardCredit=" + cardCredit + "," : "") +
			(levelOfMembership != 0 ? "levelOfMembership=" + levelOfMembership + "," : "") +
			(customerOrderList != null ? " customerOrderList=" + customerOrderList + "," : "") +
			"}";
	}

}