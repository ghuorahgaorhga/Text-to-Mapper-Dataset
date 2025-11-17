package com.store1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class InvoicesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private int customerId;

	private String invoiceDate;

	private String billingAddress;

	private String billingCity;

	private String billingState;

	private String billingCountry;

	private String billingPostalCode;

	private Double total;

	private CustomersEntity customersEntity;

	private ArrayList<InvoiceLinesEntity> invoiceLinesList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	public ArrayList<InvoiceLinesEntity> getInvoiceLinesList() {
		return invoiceLinesList;
	}

	public void setInvoiceLinesList(ArrayList<InvoiceLinesEntity> invoiceLinesList) {
		this.invoiceLinesList = invoiceLinesList;
	}

	@Override
	public String toString() {
		return "InvoicesEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(invoiceDate != null ? " invoiceDate=" + invoiceDate + "," : "") +
			(billingAddress != null ? " billingAddress=" + billingAddress + "," : "") +
			(billingCity != null ? " billingCity=" + billingCity + "," : "") +
			(billingState != null ? " billingState=" + billingState + "," : "") +
			(billingCountry != null ? " billingCountry=" + billingCountry + "," : "") +
			(billingPostalCode != null ? " billingPostalCode=" + billingPostalCode + "," : "") +
			(total != null ? " total=" + total + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(invoiceLinesList != null ? " invoiceLinesList=" + invoiceLinesList + "," : "") +
			"}";
	}

}