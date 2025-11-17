package com.customerdeliveries.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String paymentMethod;

	private String customerName;

	private String customerPhone;

	private String customerEmail;

	private String dateBecameCustomer;

	private ArrayList<RegularOrdersEntity> regularOrdersList;

	private ArrayList<CustomerAddressesEntity> customerAddressesList;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerPhone() {
		return customerPhone;
	}

	public void setCustomerPhone(String customerPhone) {
		this.customerPhone = customerPhone;
	}

	public String getCustomerEmail() {
		return customerEmail;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public String getDateBecameCustomer() {
		return dateBecameCustomer;
	}

	public void setDateBecameCustomer(String dateBecameCustomer) {
		this.dateBecameCustomer = dateBecameCustomer;
	}

	public ArrayList<RegularOrdersEntity> getRegularOrdersList() {
		return regularOrdersList;
	}

	public void setRegularOrdersList(ArrayList<RegularOrdersEntity> regularOrdersList) {
		this.regularOrdersList = regularOrdersList;
	}

	public ArrayList<CustomerAddressesEntity> getCustomerAddressesList() {
		return customerAddressesList;
	}

	public void setCustomerAddressesList(ArrayList<CustomerAddressesEntity> customerAddressesList) {
		this.customerAddressesList = customerAddressesList;
	}

	@Override
	public String toString() {
		return "CustomersEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(paymentMethod != null ? " paymentMethod=" + paymentMethod + "," : "") +
			(customerName != null ? " customerName=" + customerName + "," : "") +
			(customerPhone != null ? " customerPhone=" + customerPhone + "," : "") +
			(customerEmail != null ? " customerEmail=" + customerEmail + "," : "") +
			(dateBecameCustomer != null ? " dateBecameCustomer=" + dateBecameCustomer + "," : "") +
			(regularOrdersList != null ? " regularOrdersList=" + regularOrdersList + "," : "") +
			(customerAddressesList != null ? " customerAddressesList=" + customerAddressesList + "," : "") +
			"}";
	}

}