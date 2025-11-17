package com.credramaworkshopgroups.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefPaymentMethodsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String paymentMethodCode;

	private String paymentMethodDescription;

	private ArrayList<InvoicesEntity> invoicesList;

	public String getPaymentMethodCode() {
		return paymentMethodCode;
	}

	public void setPaymentMethodCode(String paymentMethodCode) {
		this.paymentMethodCode = paymentMethodCode;
	}

	public String getPaymentMethodDescription() {
		return paymentMethodDescription;
	}

	public void setPaymentMethodDescription(String paymentMethodDescription) {
		this.paymentMethodDescription = paymentMethodDescription;
	}

	public ArrayList<InvoicesEntity> getInvoicesList() {
		return invoicesList;
	}

	public void setInvoicesList(ArrayList<InvoicesEntity> invoicesList) {
		this.invoicesList = invoicesList;
	}

	@Override
	public String toString() {
		return "RefPaymentMethodsEntity{" +
			(paymentMethodCode != null ? " paymentMethodCode=" + paymentMethodCode + "," : "") +
			(paymentMethodDescription != null ? " paymentMethodDescription=" + paymentMethodDescription + "," : "") +
			(invoicesList != null ? " invoicesList=" + invoicesList + "," : "") +
			"}";
	}

}