package com.localgovtmdm.entity;

import java.io.Serializable;

public class BusinessRatesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int businessRatesId;

	private int cmiCrossRefId;

	private CmiCrossReferencesEntity cmiCrossReferencesEntity;

	public int getBusinessRatesId() {
		return businessRatesId;
	}

	public void setBusinessRatesId(int businessRatesId) {
		this.businessRatesId = businessRatesId;
	}

	public int getCmiCrossRefId() {
		return cmiCrossRefId;
	}

	public void setCmiCrossRefId(int cmiCrossRefId) {
		this.cmiCrossRefId = cmiCrossRefId;
	}

	public CmiCrossReferencesEntity getCmiCrossReferencesEntity() {
		return cmiCrossReferencesEntity;
	}

	public void setCmiCrossReferencesEntity(CmiCrossReferencesEntity cmiCrossReferencesEntity) {
		this.cmiCrossReferencesEntity = cmiCrossReferencesEntity;
	}

	@Override
	public String toString() {
		return "BusinessRatesEntity{" +
			(businessRatesId != 0 ? "businessRatesId=" + businessRatesId + "," : "") +
			(cmiCrossRefId != 0 ? "cmiCrossRefId=" + cmiCrossRefId + "," : "") +
			(cmiCrossReferencesEntity != null ? " cmiCrossReferencesEntity=" + cmiCrossReferencesEntity + "," : "") +
			"}";
	}

}