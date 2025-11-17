package com.insurancefnol.entity;

import java.io.Serializable;

public class ClaimsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int claimId;

	private int fNOLId;

	private String effectiveDate;

	private FirstNotificationOfLossEntity firstNotificationOfLossEntity;

	private SettlementsEntity settlementsEntity;

	public int getClaimId() {
		return claimId;
	}

	public void setClaimId(int claimId) {
		this.claimId = claimId;
	}

	public int getFNOLId() {
		return fNOLId;
	}

	public void setFNOLId(int fNOLId) {
		this.fNOLId = fNOLId;
	}

	public String getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public FirstNotificationOfLossEntity getFirstNotificationOfLossEntity() {
		return firstNotificationOfLossEntity;
	}

	public void setFirstNotificationOfLossEntity(FirstNotificationOfLossEntity firstNotificationOfLossEntity) {
		this.firstNotificationOfLossEntity = firstNotificationOfLossEntity;
	}

	public SettlementsEntity getSettlementsEntity() {
		return settlementsEntity;
	}

	public void setSettlementsEntity(SettlementsEntity settlementsEntity) {
		this.settlementsEntity = settlementsEntity;
	}

	@Override
	public String toString() {
		return "ClaimsEntity{" +
			(claimId != 0 ? "claimId=" + claimId + "," : "") +
			(fNOLId != 0 ? "fNOLId=" + fNOLId + "," : "") +
			(effectiveDate != null ? " effectiveDate=" + effectiveDate + "," : "") +
			(firstNotificationOfLossEntity != null ? " firstNotificationOfLossEntity=" + firstNotificationOfLossEntity + "," : "") +
			(settlementsEntity != null ? " settlementsEntity=" + settlementsEntity + "," : "") +
			"}";
	}

}