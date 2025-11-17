package com.restaurantbills.entity;

import java.io.Serializable;

public class CustomerOrderEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private int branchId;

	private String dishName;

	private int quantity;

	private BranchEntity branchEntity;

	private CustomerEntity customerEntity;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getBranchId() {
		return branchId;
	}

	public void setBranchId(int branchId) {
		this.branchId = branchId;
	}

	public String getDishName() {
		return dishName;
	}

	public void setDishName(String dishName) {
		this.dishName = dishName;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public BranchEntity getBranchEntity() {
		return branchEntity;
	}

	public void setBranchEntity(BranchEntity branchEntity) {
		this.branchEntity = branchEntity;
	}

	public CustomerEntity getCustomerEntity() {
		return customerEntity;
	}

	public void setCustomerEntity(CustomerEntity customerEntity) {
		this.customerEntity = customerEntity;
	}

	@Override
	public String toString() {
		return "CustomerOrderEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(branchId != 0 ? "branchId=" + branchId + "," : "") +
			(dishName != null ? " dishName=" + dishName + "," : "") +
			(quantity != 0 ? "quantity=" + quantity + "," : "") +
			(branchEntity != null ? " branchEntity=" + branchEntity + "," : "") +
			(customerEntity != null ? " customerEntity=" + customerEntity + "," : "") +
			"}";
	}

}