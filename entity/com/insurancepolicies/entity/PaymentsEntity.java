package com.insurancepolicies.entity;

import java.io.Serializable;

public class PaymentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int paymentId;

	private int settlementId;

	private String paymentMethodCode;

	private String datePaymentMade;

	private int amountPayment;

	private SettlementsEntity settlementsEntity;

	public int getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(int paymentId) {
		this.paymentId = paymentId;
	}

	public int getSettlementId() {
		return settlementId;
	}

	public void setSettlementId(int settlementId) {
		this.settlementId = settlementId;
	}

	public String getPaymentMethodCode() {
		return paymentMethodCode;
	}

	public void setPaymentMethodCode(String paymentMethodCode) {
		this.paymentMethodCode = paymentMethodCode;
	}

	public String getDatePaymentMade() {
		return datePaymentMade;
	}

	public void setDatePaymentMade(String datePaymentMade) {
		this.datePaymentMade = datePaymentMade;
	}

	public int getAmountPayment() {
		return amountPayment;
	}

	public void setAmountPayment(int amountPayment) {
		this.amountPayment = amountPayment;
	}

	public SettlementsEntity getSettlementsEntity() {
		return settlementsEntity;
	}

	public void setSettlementsEntity(SettlementsEntity settlementsEntity) {
		this.settlementsEntity = settlementsEntity;
	}

	@Override
	public String toString() {
		return "PaymentsEntity{" +
			(paymentId != 0 ? "paymentId=" + paymentId + "," : "") +
			(settlementId != 0 ? "settlementId=" + settlementId + "," : "") +
			(paymentMethodCode != null ? " paymentMethodCode=" + paymentMethodCode + "," : "") +
			(datePaymentMade != null ? " datePaymentMade=" + datePaymentMade + "," : "") +
			(amountPayment != 0 ? "amountPayment=" + amountPayment + "," : "") +
			(settlementsEntity != null ? " settlementsEntity=" + settlementsEntity + "," : "") +
			"}";
	}

}