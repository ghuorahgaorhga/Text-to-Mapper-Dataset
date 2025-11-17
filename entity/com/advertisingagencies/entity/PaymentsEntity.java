package com.advertisingagencies.entity;

import java.io.Serializable;

public class PaymentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int paymentId;

	private int invoiceId;

	private String paymentDetails;

	private InvoicesEntity invoicesEntity;

	public int getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(int paymentId) {
		this.paymentId = paymentId;
	}

	public int getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}

	public String getPaymentDetails() {
		return paymentDetails;
	}

	public void setPaymentDetails(String paymentDetails) {
		this.paymentDetails = paymentDetails;
	}

	public InvoicesEntity getInvoicesEntity() {
		return invoicesEntity;
	}

	public void setInvoicesEntity(InvoicesEntity invoicesEntity) {
		this.invoicesEntity = invoicesEntity;
	}

	@Override
	public String toString() {
		return "PaymentsEntity{" +
			(paymentId != 0 ? "paymentId=" + paymentId + "," : "") +
			(invoiceId != 0 ? "invoiceId=" + invoiceId + "," : "") +
			(paymentDetails != null ? " paymentDetails=" + paymentDetails + "," : "") +
			(invoicesEntity != null ? " invoicesEntity=" + invoicesEntity + "," : "") +
			"}";
	}

}