package com.insuranceandeclaims.entity;

import java.io.Serializable;

public class ClaimsProcessingStagesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int claimStageId;

	private int nextClaimStageId;

	private String claimStatusName;

	private String claimStatusDescription;

	public int getClaimStageId() {
		return claimStageId;
	}

	public void setClaimStageId(int claimStageId) {
		this.claimStageId = claimStageId;
	}

	public int getNextClaimStageId() {
		return nextClaimStageId;
	}

	public void setNextClaimStageId(int nextClaimStageId) {
		this.nextClaimStageId = nextClaimStageId;
	}

	public String getClaimStatusName() {
		return claimStatusName;
	}

	public void setClaimStatusName(String claimStatusName) {
		this.claimStatusName = claimStatusName;
	}

	public String getClaimStatusDescription() {
		return claimStatusDescription;
	}

	public void setClaimStatusDescription(String claimStatusDescription) {
		this.claimStatusDescription = claimStatusDescription;
	}

	@Override
	public String toString() {
		return "ClaimsProcessingStagesEntity{" +
			(claimStageId != 0 ? "claimStageId=" + claimStageId + "," : "") +
			(nextClaimStageId != 0 ? "nextClaimStageId=" + nextClaimStageId + "," : "") +
			(claimStatusName != null ? " claimStatusName=" + claimStatusName + "," : "") +
			(claimStatusDescription != null ? " claimStatusDescription=" + claimStatusDescription + "," : "") +
			"}";
	}

}