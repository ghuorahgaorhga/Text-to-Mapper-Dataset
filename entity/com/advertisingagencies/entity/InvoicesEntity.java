package com.advertisingagencies.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class InvoicesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int invoiceId;

	private int clientId;

	private String invoiceStatus;

	private String invoiceDetails;

	private ClientsEntity clientsEntity;

	private ArrayList<PaymentsEntity> paymentsList;

	public int getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}

	public int getClientId() {
		return clientId;
	}

	public void setClientId(int clientId) {
		this.clientId = clientId;
	}

	public String getInvoiceStatus() {
		return invoiceStatus;
	}

	public void setInvoiceStatus(String invoiceStatus) {
		this.invoiceStatus = invoiceStatus;
	}

	public String getInvoiceDetails() {
		return invoiceDetails;
	}

	public void setInvoiceDetails(String invoiceDetails) {
		this.invoiceDetails = invoiceDetails;
	}

	public ClientsEntity getClientsEntity() {
		return clientsEntity;
	}

	public void setClientsEntity(ClientsEntity clientsEntity) {
		this.clientsEntity = clientsEntity;
	}

	public ArrayList<PaymentsEntity> getPaymentsList() {
		return paymentsList;
	}

	public void setPaymentsList(ArrayList<PaymentsEntity> paymentsList) {
		this.paymentsList = paymentsList;
	}

	@Override
	public String toString() {
		return "InvoicesEntity{" +
			(invoiceId != 0 ? "invoiceId=" + invoiceId + "," : "") +
			(clientId != 0 ? "clientId=" + clientId + "," : "") +
			(invoiceStatus != null ? " invoiceStatus=" + invoiceStatus + "," : "") +
			(invoiceDetails != null ? " invoiceDetails=" + invoiceDetails + "," : "") +
			(clientsEntity != null ? " clientsEntity=" + clientsEntity + "," : "") +
			(paymentsList != null ? " paymentsList=" + paymentsList + "," : "") +
			"}";
	}

}