package com.ecommerce.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class InvoicesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int invoiceNumber;

	private String invoiceStatusCode;

	private String invoiceDate;

	private ArrayList<ShipmentsEntity> shipmentsList;

	public int getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(int invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public String getInvoiceStatusCode() {
		return invoiceStatusCode;
	}

	public void setInvoiceStatusCode(String invoiceStatusCode) {
		this.invoiceStatusCode = invoiceStatusCode;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public ArrayList<ShipmentsEntity> getShipmentsList() {
		return shipmentsList;
	}

	public void setShipmentsList(ArrayList<ShipmentsEntity> shipmentsList) {
		this.shipmentsList = shipmentsList;
	}

	@Override
	public String toString() {
		return "InvoicesEntity{" +
			(invoiceNumber != 0 ? "invoiceNumber=" + invoiceNumber + "," : "") +
			(invoiceStatusCode != null ? " invoiceStatusCode=" + invoiceStatusCode + "," : "") +
			(invoiceDate != null ? " invoiceDate=" + invoiceDate + "," : "") +
			(shipmentsList != null ? " shipmentsList=" + shipmentsList + "," : "") +
			"}";
	}

}