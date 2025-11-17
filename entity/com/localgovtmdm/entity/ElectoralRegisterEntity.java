package com.localgovtmdm.entity;

import java.io.Serializable;

public class ElectoralRegisterEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int electoralRegisterId;

	private int cmiCrossRefId;

	private CmiCrossReferencesEntity cmiCrossReferencesEntity;

	public int getElectoralRegisterId() {
		return electoralRegisterId;
	}

	public void setElectoralRegisterId(int electoralRegisterId) {
		this.electoralRegisterId = electoralRegisterId;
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
		return "ElectoralRegisterEntity{" +
			(electoralRegisterId != 0 ? "electoralRegisterId=" + electoralRegisterId + "," : "") +
			(cmiCrossRefId != 0 ? "cmiCrossRefId=" + cmiCrossRefId + "," : "") +
			(cmiCrossReferencesEntity != null ? " cmiCrossReferencesEntity=" + cmiCrossReferencesEntity + "," : "") +
			"}";
	}

}