package com.sakila1.entity;

import java.io.Serializable;

public class PaymentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int paymentId;

	private int customerId;

	private int staffId;

	private int rentalId;

	private Double amount;

	private String paymentDate;

	private String lastUpdate;

	private StaffEntity staffEntity;

	private CustomerEntity customerEntity;

	private RentalEntity rentalEntity;

	public int getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(int paymentId) {
		this.paymentId = paymentId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public int getRentalId() {
		return rentalId;
	}

	public void setRentalId(int rentalId) {
		this.rentalId = rentalId;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(String paymentDate) {
		this.paymentDate = paymentDate;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public StaffEntity getStaffEntity() {
		return staffEntity;
	}

	public void setStaffEntity(StaffEntity staffEntity) {
		this.staffEntity = staffEntity;
	}

	public CustomerEntity getCustomerEntity() {
		return customerEntity;
	}

	public void setCustomerEntity(CustomerEntity customerEntity) {
		this.customerEntity = customerEntity;
	}

	public RentalEntity getRentalEntity() {
		return rentalEntity;
	}

	public void setRentalEntity(RentalEntity rentalEntity) {
		this.rentalEntity = rentalEntity;
	}

	@Override
	public String toString() {
		return "PaymentEntity{" +
			(paymentId != 0 ? "paymentId=" + paymentId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(staffId != 0 ? " staffId=" + staffId + "," : "") +
			(rentalId != 0 ? "rentalId=" + rentalId + "," : "") +
			(amount != null ? " amount=" + amount + "," : "") +
			(paymentDate != null ? " paymentDate=" + paymentDate + "," : "") +
			(lastUpdate != null ? " lastUpdate=" + lastUpdate + "," : "") +
			(staffEntity != null ? " staffEntity=" + staffEntity + "," : "") +
			(customerEntity != null ? " customerEntity=" + customerEntity + "," : "") +
			(rentalEntity != null ? " rentalEntity=" + rentalEntity + "," : "") +
			"}";
	}

}