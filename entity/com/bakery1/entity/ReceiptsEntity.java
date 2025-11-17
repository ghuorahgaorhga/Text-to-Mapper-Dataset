package com.bakery1.entity;

import java.io.Serializable;

public class ReceiptsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int receiptNumber;

	private String date;

	private int customerId;

	private CustomersEntity customersEntity;

	public int getReceiptNumber() {
		return receiptNumber;
	}

	public void setReceiptNumber(int receiptNumber) {
		this.receiptNumber = receiptNumber;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	@Override
	public String toString() {
		return "ReceiptsEntity{" +
			(receiptNumber != 0 ? "receiptNumber=" + receiptNumber + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			"}";
	}

}