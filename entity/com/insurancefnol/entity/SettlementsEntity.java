package com.insurancefnol.entity;

import java.io.Serializable;

public class SettlementsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int settlementId;

	private int claimId;

	private String effectiveDate;

	private Double settlementAmount;

	private ClaimsEntity claimsEntity;

	public int getSettlementId() {
		return settlementId;
	}

	public void setSettlementId(int settlementId) {
		this.settlementId = settlementId;
	}

	public int getClaimId() {
		return claimId;
	}

	public void setClaimId(int claimId) {
		this.claimId = claimId;
	}

	public String getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public Double getSettlementAmount() {
		return settlementAmount;
	}

	public void setSettlementAmount(Double settlementAmount) {
		this.settlementAmount = settlementAmount;
	}

	public ClaimsEntity getClaimsEntity() {
		return claimsEntity;
	}

	public void setClaimsEntity(ClaimsEntity claimsEntity) {
		this.claimsEntity = claimsEntity;
	}

	@Override
	public String toString() {
		return "SettlementsEntity{" +
			(settlementId != 0 ? "settlementId=" + settlementId + "," : "") +
			(claimId != 0 ? "claimId=" + claimId + "," : "") +
			(effectiveDate != null ? " effectiveDate=" + effectiveDate + "," : "") +
			(settlementAmount != null ? " settlementAmount=" + settlementAmount + "," : "") +
			(claimsEntity != null ? " claimsEntity=" + claimsEntity + "," : "") +
			"}";
	}

}