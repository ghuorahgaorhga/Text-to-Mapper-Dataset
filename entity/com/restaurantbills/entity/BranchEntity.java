package com.restaurantbills.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BranchEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int branchId;

	private String manager;

	private int yearsOpened;

	private String locationOfOffice;

	private ArrayList<CustomerOrderEntity> customerOrderList;

	public int getBranchId() {
		return branchId;
	}

	public void setBranchId(int branchId) {
		this.branchId = branchId;
	}

	public String getManager() {
		return manager;
	}

	public void setManager(String manager) {
		this.manager = manager;
	}

	public int getYearsOpened() {
		return yearsOpened;
	}

	public void setYearsOpened(int yearsOpened) {
		this.yearsOpened = yearsOpened;
	}

	public String getLocationOfOffice() {
		return locationOfOffice;
	}

	public void setLocationOfOffice(String locationOfOffice) {
		this.locationOfOffice = locationOfOffice;
	}

	public ArrayList<CustomerOrderEntity> getCustomerOrderList() {
		return customerOrderList;
	}

	public void setCustomerOrderList(ArrayList<CustomerOrderEntity> customerOrderList) {
		this.customerOrderList = customerOrderList;
	}

	@Override
	public String toString() {
		return "BranchEntity{" +
			(branchId != 0 ? "branchId=" + branchId + "," : "") +
			(manager != null ? " manager=" + manager + "," : "") +
			(yearsOpened != 0 ? "yearsOpened=" + yearsOpened + "," : "") +
			(locationOfOffice != null ? " locationOfOffice=" + locationOfOffice + "," : "") +
			(customerOrderList != null ? " customerOrderList=" + customerOrderList + "," : "") +
			"}";
	}

}