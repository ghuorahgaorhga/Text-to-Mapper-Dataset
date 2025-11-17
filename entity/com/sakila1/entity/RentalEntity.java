package com.sakila1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RentalEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int rentalId;

	private String rentalDate;

	private int inventoryId;

	private int customerId;

	private String returnDate;

	private int staffId;

	private String lastUpdate;

	private ArrayList<PaymentEntity> paymentList;

	private CustomerEntity customerEntity;

	private InventoryEntity inventoryEntity;

	private StaffEntity staffEntity;

	public int getRentalId() {
		return rentalId;
	}

	public void setRentalId(int rentalId) {
		this.rentalId = rentalId;
	}

	public String getRentalDate() {
		return rentalDate;
	}

	public void setRentalDate(String rentalDate) {
		this.rentalDate = rentalDate;
	}

	public int getInventoryId() {
		return inventoryId;
	}

	public void setInventoryId(int inventoryId) {
		this.inventoryId = inventoryId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(String returnDate) {
		this.returnDate = returnDate;
	}

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public ArrayList<PaymentEntity> getPaymentList() {
		return paymentList;
	}

	public void setPaymentList(ArrayList<PaymentEntity> paymentList) {
		this.paymentList = paymentList;
	}

	public CustomerEntity getCustomerEntity() {
		return customerEntity;
	}

	public void setCustomerEntity(CustomerEntity customerEntity) {
		this.customerEntity = customerEntity;
	}

	public InventoryEntity getInventoryEntity() {
		return inventoryEntity;
	}

	public void setInventoryEntity(InventoryEntity inventoryEntity) {
		this.inventoryEntity = inventoryEntity;
	}

	public StaffEntity getStaffEntity() {
		return staffEntity;
	}

	public void setStaffEntity(StaffEntity staffEntity) {
		this.staffEntity = staffEntity;
	}

	@Override
	public String toString() {
		return "RentalEntity{" +
			(rentalId != 0 ? "rentalId=" + rentalId + "," : "") +
			(rentalDate != null ? " rentalDate=" + rentalDate + "," : "") +
			(inventoryId != 0 ? " inventoryId=" + inventoryId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(returnDate != null ? " returnDate=" + returnDate + "," : "") +
			(staffId != 0 ? " staffId=" + staffId + "," : "") +
			(lastUpdate != null ? " lastUpdate=" + lastUpdate + "," : "") +
			(paymentList != null ? " paymentList=" + paymentList + "," : "") +
			(customerEntity != null ? " customerEntity=" + customerEntity + "," : "") +
			(inventoryEntity != null ? " inventoryEntity=" + inventoryEntity + "," : "") +
			(staffEntity != null ? " staffEntity=" + staffEntity + "," : "") +
			"}";
	}

}