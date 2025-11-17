package com.drivingschool.entity;

import java.io.Serializable;

public class CustomerPaymentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String datetimePayment;

	private String paymentMethodCode;

	private Double amountPayment;

	private CustomersEntity customersEntity;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getDatetimePayment() {
		return datetimePayment;
	}

	public void setDatetimePayment(String datetimePayment) {
		this.datetimePayment = datetimePayment;
	}

	public String getPaymentMethodCode() {
		return paymentMethodCode;
	}

	public void setPaymentMethodCode(String paymentMethodCode) {
		this.paymentMethodCode = paymentMethodCode;
	}

	public Double getAmountPayment() {
		return amountPayment;
	}

	public void setAmountPayment(Double amountPayment) {
		this.amountPayment = amountPayment;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	@Override
	public String toString() {
		return "CustomerPaymentsEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(datetimePayment != null ? " datetimePayment=" + datetimePayment + "," : "") +
			(paymentMethodCode != null ? " paymentMethodCode=" + paymentMethodCode + "," : "") +
			(amountPayment != null ? " amountPayment=" + amountPayment + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			"}";
	}

}