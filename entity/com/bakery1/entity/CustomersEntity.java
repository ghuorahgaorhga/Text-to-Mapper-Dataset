package com.bakery1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String lastName;

	private String firstName;

	private ArrayList<ReceiptsEntity> receiptsList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public ArrayList<ReceiptsEntity> getReceiptsList() {
		return receiptsList;
	}

	public void setReceiptsList(ArrayList<ReceiptsEntity> receiptsList) {
		this.receiptsList = receiptsList;
	}

	@Override
	public String toString() {
		return "CustomersEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(receiptsList != null ? " receiptsList=" + receiptsList + "," : "") +
			"}";
	}

}