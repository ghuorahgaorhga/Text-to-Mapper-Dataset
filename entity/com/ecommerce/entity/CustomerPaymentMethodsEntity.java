package com.ecommerce.entity;

import java.io.Serializable;

public class CustomerPaymentMethodsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String paymentMethodCode;

	private CustomersEntity customersEntity;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getPaymentMethodCode() {
		return paymentMethodCode;
	}

	public void setPaymentMethodCode(String paymentMethodCode) {
		this.paymentMethodCode = paymentMethodCode;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	@Override
	public String toString() {
		return "CustomerPaymentMethodsEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(paymentMethodCode != null ? " paymentMethodCode=" + paymentMethodCode + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			"}";
	}

}