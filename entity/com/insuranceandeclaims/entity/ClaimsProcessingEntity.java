package com.insuranceandeclaims.entity;

import java.io.Serializable;

public class ClaimsProcessingEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int claimProcessingId;

	private int claimId;

	private String claimOutcomeCode;

	private int claimStageId;

	private int staffId;

	private StaffEntity staffEntity;

	private ClaimHeadersEntity claimHeadersEntity;

	public int getClaimProcessingId() {
		return claimProcessingId;
	}

	public void setClaimProcessingId(int claimProcessingId) {
		this.claimProcessingId = claimProcessingId;
	}

	public int getClaimId() {
		return claimId;
	}

	public void setClaimId(int claimId) {
		this.claimId = claimId;
	}

	public String getClaimOutcomeCode() {
		return claimOutcomeCode;
	}

	public void setClaimOutcomeCode(String claimOutcomeCode) {
		this.claimOutcomeCode = claimOutcomeCode;
	}

	public int getClaimStageId() {
		return claimStageId;
	}

	public void setClaimStageId(int claimStageId) {
		this.claimStageId = claimStageId;
	}

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public StaffEntity getStaffEntity() {
		return staffEntity;
	}

	public void setStaffEntity(StaffEntity staffEntity) {
		this.staffEntity = staffEntity;
	}

	public ClaimHeadersEntity getClaimHeadersEntity() {
		return claimHeadersEntity;
	}

	public void setClaimHeadersEntity(ClaimHeadersEntity claimHeadersEntity) {
		this.claimHeadersEntity = claimHeadersEntity;
	}

	@Override
	public String toString() {
		return "ClaimsProcessingEntity{" +
			(claimProcessingId != 0 ? "claimProcessingId=" + claimProcessingId + "," : "") +
			(claimId != 0 ? "claimId=" + claimId + "," : "") +
			(claimOutcomeCode != null ? " claimOutcomeCode=" + claimOutcomeCode + "," : "") +
			(claimStageId != 0 ? "claimStageId=" + claimStageId + "," : "") +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			(staffEntity != null ? " staffEntity=" + staffEntity + "," : "") +
			(claimHeadersEntity != null ? " claimHeadersEntity=" + claimHeadersEntity + "," : "") +
			"}";
	}

}