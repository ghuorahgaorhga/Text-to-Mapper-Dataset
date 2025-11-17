package com.trackingorders.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class InvoicesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int invoiceNumber;

	private String invoiceDate;

	private String invoiceDetails;

	private ArrayList<ShipmentsEntity> shipmentsList;

	public int getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(int invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public String getInvoiceDetails() {
		return invoiceDetails;
	}

	public void setInvoiceDetails(String invoiceDetails) {
		this.invoiceDetails = invoiceDetails;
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
			(invoiceDate != null ? " invoiceDate=" + invoiceDate + "," : "") +
			(invoiceDetails != null ? " invoiceDetails=" + invoiceDetails + "," : "") +
			(shipmentsList != null ? " shipmentsList=" + shipmentsList + "," : "") +
			"}";
	}

}