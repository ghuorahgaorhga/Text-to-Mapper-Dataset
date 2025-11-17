package com.localgovtmdm.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomerMasterIndexEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int masterCustomerId;

	private String cmiDetails;

	private ArrayList<CmiCrossReferencesEntity> cmiCrossReferencesList;

	public int getMasterCustomerId() {
		return masterCustomerId;
	}

	public void setMasterCustomerId(int masterCustomerId) {
		this.masterCustomerId = masterCustomerId;
	}

	public String getCmiDetails() {
		return cmiDetails;
	}

	public void setCmiDetails(String cmiDetails) {
		this.cmiDetails = cmiDetails;
	}

	public ArrayList<CmiCrossReferencesEntity> getCmiCrossReferencesList() {
		return cmiCrossReferencesList;
	}

	public void setCmiCrossReferencesList(ArrayList<CmiCrossReferencesEntity> cmiCrossReferencesList) {
		this.cmiCrossReferencesList = cmiCrossReferencesList;
	}

	@Override
	public String toString() {
		return "CustomerMasterIndexEntity{" +
			(masterCustomerId != 0 ? "masterCustomerId=" + masterCustomerId + "," : "") +
			(cmiDetails != null ? " cmiDetails=" + cmiDetails + "," : "") +
			(cmiCrossReferencesList != null ? " cmiCrossReferencesList=" + cmiCrossReferencesList + "," : "") +
			"}";
	}

}