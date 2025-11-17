package com.localgovtmdm.entity;

import java.io.Serializable;

public class BenefitsOverpaymentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int councilTaxId;

	private int cmiCrossRefId;

	private CmiCrossReferencesEntity cmiCrossReferencesEntity;

	public int getCouncilTaxId() {
		return councilTaxId;
	}

	public void setCouncilTaxId(int councilTaxId) {
		this.councilTaxId = councilTaxId;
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
		return "BenefitsOverpaymentsEntity{" +
			(councilTaxId != 0 ? "councilTaxId=" + councilTaxId + "," : "") +
			(cmiCrossRefId != 0 ? "cmiCrossRefId=" + cmiCrossRefId + "," : "") +
			(cmiCrossReferencesEntity != null ? " cmiCrossReferencesEntity=" + cmiCrossReferencesEntity + "," : "") +
			"}";
	}

}