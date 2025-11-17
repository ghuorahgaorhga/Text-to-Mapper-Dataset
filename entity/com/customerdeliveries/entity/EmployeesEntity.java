package com.customerdeliveries.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class EmployeesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int employeeId;

	private int employeeAddressId;

	private String employeeName;

	private String employeePhone;

	private AddressesEntity addressesEntity;

	private ArrayList<OrderDeliveriesEntity> orderDeliveriesList;

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public int getEmployeeAddressId() {
		return employeeAddressId;
	}

	public void setEmployeeAddressId(int employeeAddressId) {
		this.employeeAddressId = employeeAddressId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getEmployeePhone() {
		return employeePhone;
	}

	public void setEmployeePhone(String employeePhone) {
		this.employeePhone = employeePhone;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	public ArrayList<OrderDeliveriesEntity> getOrderDeliveriesList() {
		return orderDeliveriesList;
	}

	public void setOrderDeliveriesList(ArrayList<OrderDeliveriesEntity> orderDeliveriesList) {
		this.orderDeliveriesList = orderDeliveriesList;
	}

	@Override
	public String toString() {
		return "EmployeesEntity{" +
			(employeeId != 0 ? "employeeId=" + employeeId + "," : "") +
			(employeeAddressId != 0 ? "employeeAddressId=" + employeeAddressId + "," : "") +
			(employeeName != null ? " employeeName=" + employeeName + "," : "") +
			(employeePhone != null ? " employeePhone=" + employeePhone + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(orderDeliveriesList != null ? " orderDeliveriesList=" + orderDeliveriesList + "," : "") +
			"}";
	}

}