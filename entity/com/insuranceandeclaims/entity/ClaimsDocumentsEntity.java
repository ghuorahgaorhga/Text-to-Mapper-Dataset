package com.insuranceandeclaims.entity;

import java.io.Serializable;

public class ClaimsDocumentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int claimId;

	private String documentTypeCode;

	private int createdByStaffId;

	private int createdDate;

	private StaffEntity staffEntity;

	private ClaimHeadersEntity claimHeadersEntity;

	public int getClaimId() {
		return claimId;
	}

	public void setClaimId(int claimId) {
		this.claimId = claimId;
	}

	public String getDocumentTypeCode() {
		return documentTypeCode;
	}

	public void setDocumentTypeCode(String documentTypeCode) {
		this.documentTypeCode = documentTypeCode;
	}

	public int getCreatedByStaffId() {
		return createdByStaffId;
	}

	public void setCreatedByStaffId(int createdByStaffId) {
		this.createdByStaffId = createdByStaffId;
	}

	public int getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(int createdDate) {
		this.createdDate = createdDate;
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
		return "ClaimsDocumentsEntity{" +
			(claimId != 0 ? "claimId=" + claimId + "," : "") +
			(documentTypeCode != null ? " documentTypeCode=" + documentTypeCode + "," : "") +
			(createdByStaffId != 0 ? "createdByStaffId=" + createdByStaffId + "," : "") +
			(createdDate != 0 ? "createdDate=" + createdDate + "," : "") +
			(staffEntity != null ? " staffEntity=" + staffEntity + "," : "") +
			(claimHeadersEntity != null ? " claimHeadersEntity=" + claimHeadersEntity + "," : "") +
			"}";
	}

}