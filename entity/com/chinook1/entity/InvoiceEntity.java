package com.chinook1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class InvoiceEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int invoiceId;

	private int customerId;

	private String invoiceDate;

	private String billingAddress;

	private String billingCity;

	private String billingState;

	private String billingCountry;

	private String billingPostalCode;

	private Double total;

	private CustomerEntity customerEntity;

	private ArrayList<InvoicelineEntity> invoicelineList;

	public int getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public String getBillingAddress() {
		return billingAddress;
	}

	public void setBillingAddress(String billingAddress) {
		this.billingAddress = billingAddress;
	}

	public String getBillingCity() {
		return billingCity;
	}

	public void setBillingCity(String billingCity) {
		this.billingCity = billingCity;
	}

	public String getBillingState() {
		return billingState;
	}

	public void setBillingState(String billingState) {
		this.billingState = billingState;
	}

	public String getBillingCountry() {
		return billingCountry;
	}

	public void setBillingCountry(String billingCountry) {
		this.billingCountry = billingCountry;
	}

	public String getBillingPostalCode() {
		return billingPostalCode;
	}

	public void setBillingPostalCode(String billingPostalCode) {
		this.billingPostalCode = billingPostalCode;
	}

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	public CustomerEntity getCustomerEntity() {
		return customerEntity;
	}

	public void setCustomerEntity(CustomerEntity customerEntity) {
		this.customerEntity = customerEntity;
	}

	public ArrayList<InvoicelineEntity> getInvoicelineList() {
		return invoicelineList;
	}

	public void setInvoicelineList(ArrayList<InvoicelineEntity> invoicelineList) {
		this.invoicelineList = invoicelineList;
	}

	@Override
	public String toString() {
		return "InvoiceEntity{" +
			(invoiceId != 0 ? "invoiceId=" + invoiceId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(invoiceDate != null ? " invoiceDate=" + invoiceDate + "," : "") +
			(billingAddress != null ? " billingAddress=" + billingAddress + "," : "") +
			(billingCity != null ? " billingCity=" + billingCity + "," : "") +
			(billingState != null ? " billingState=" + billingState + "," : "") +
			(billingCountry != null ? " billingCountry=" + billingCountry + "," : "") +
			(billingPostalCode != null ? " billingPostalCode=" + billingPostalCode + "," : "") +
			(total != null ? " total=" + total + "," : "") +
			(customerEntity != null ? " customerEntity=" + customerEntity + "," : "") +
			(invoicelineList != null ? " invoicelineList=" + invoicelineList + "," : "") +
			"}";
	}

}