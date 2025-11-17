package com.dogkennels.entity;

import java.io.Serializable;

public class ChargesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int chargeId;

	private String chargeType;

	private Double chargeAmount;

	public int getChargeId() {
		return chargeId;
	}

	public void setChargeId(int chargeId) {
		this.chargeId = chargeId;
	}

	public String getChargeType() {
		return chargeType;
	}

	public void setChargeType(String chargeType) {
		this.chargeType = chargeType;
	}

	public Double getChargeAmount() {
		return chargeAmount;
	}

	public void setChargeAmount(Double chargeAmount) {
		this.chargeAmount = chargeAmount;
	}

	@Override
	public String toString() {
		return "ChargesEntity{" +
			(chargeId != 0 ? "chargeId=" + chargeId + "," : "") +
			(chargeType != null ? " chargeType=" + chargeType + "," : "") +
			(chargeAmount != null ? " chargeAmount=" + chargeAmount + "," : "") +
			"}";
	}

}