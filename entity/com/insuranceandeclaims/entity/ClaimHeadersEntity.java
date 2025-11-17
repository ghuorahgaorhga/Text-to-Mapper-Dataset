package com.insuranceandeclaims.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ClaimHeadersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int claimHeaderId;

	private String claimStatusCode;

	private String claimTypeCode;

	private int policyId;

	private String dateOfClaim;

	private String dateOfSettlement;

	private Double amountClaimed;

	private Double amountPiad;

	private PoliciesEntity policiesEntity;

	private ArrayList<ClaimsDocumentsEntity> claimsDocumentsList;

	private ArrayList<ClaimsProcessingEntity> claimsProcessingList;

	public int getClaimHeaderId() {
		return claimHeaderId;
	}

	public void setClaimHeaderId(int claimHeaderId) {
		this.claimHeaderId = claimHeaderId;
	}

	public String getClaimStatusCode() {
		return claimStatusCode;
	}

	public void setClaimStatusCode(String claimStatusCode) {
		this.claimStatusCode = claimStatusCode;
	}

	public String getClaimTypeCode() {
		return claimTypeCode;
	}

	public void setClaimTypeCode(String claimTypeCode) {
		this.claimTypeCode = claimTypeCode;
	}

	public int getPolicyId() {
		return policyId;
	}

	public void setPolicyId(int policyId) {
		this.policyId = policyId;
	}

	public String getDateOfClaim() {
		return dateOfClaim;
	}

	public void setDateOfClaim(String dateOfClaim) {
		this.dateOfClaim = dateOfClaim;
	}

	public String getDateOfSettlement() {
		return dateOfSettlement;
	}

	public void setDateOfSettlement(String dateOfSettlement) {
		this.dateOfSettlement = dateOfSettlement;
	}

	public Double getAmountClaimed() {
		return amountClaimed;
	}

	public void setAmountClaimed(Double amountClaimed) {
		this.amountClaimed = amountClaimed;
	}

	public Double getAmountPiad() {
		return amountPiad;
	}

	public void setAmountPiad(Double amountPiad) {
		this.amountPiad = amountPiad;
	}

	public PoliciesEntity getPoliciesEntity() {
		return policiesEntity;
	}

	public void setPoliciesEntity(PoliciesEntity policiesEntity) {
		this.policiesEntity = policiesEntity;
	}

	public ArrayList<ClaimsDocumentsEntity> getClaimsDocumentsList() {
		return claimsDocumentsList;
	}

	public void setClaimsDocumentsList(ArrayList<ClaimsDocumentsEntity> claimsDocumentsList) {
		this.claimsDocumentsList = claimsDocumentsList;
	}

	public ArrayList<ClaimsProcessingEntity> getClaimsProcessingList() {
		return claimsProcessingList;
	}

	public void setClaimsProcessingList(ArrayList<ClaimsProcessingEntity> claimsProcessingList) {
		this.claimsProcessingList = claimsProcessingList;
	}

	@Override
	public String toString() {
		return "ClaimHeadersEntity{" +
			(claimHeaderId != 0 ? "claimHeaderId=" + claimHeaderId + "," : "") +
			(claimStatusCode != null ? " claimStatusCode=" + claimStatusCode + "," : "") +
			(claimTypeCode != null ? " claimTypeCode=" + claimTypeCode + "," : "") +
			(policyId != 0 ? "policyId=" + policyId + "," : "") +
			(dateOfClaim != null ? " dateOfClaim=" + dateOfClaim + "," : "") +
			(dateOfSettlement != null ? " dateOfSettlement=" + dateOfSettlement + "," : "") +
			(amountClaimed != null ? " amountClaimed=" + amountClaimed + "," : "") +
			(amountPiad != null ? " amountPiad=" + amountPiad + "," : "") +
			(policiesEntity != null ? " policiesEntity=" + policiesEntity + "," : "") +
			(claimsDocumentsList != null ? " claimsDocumentsList=" + claimsDocumentsList + "," : "") +
			(claimsProcessingList != null ? " claimsProcessingList=" + claimsProcessingList + "," : "") +
			"}";
	}

}