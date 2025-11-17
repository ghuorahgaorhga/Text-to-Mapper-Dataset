package com.credoccontrolsystems.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefShippingAgentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String shippingAgentCode;

	private String shippingAgentName;

	private String shippingAgentDescription;

	private ArrayList<DocumentsEntity> documentsList;

	public String getShippingAgentCode() {
		return shippingAgentCode;
	}

	public void setShippingAgentCode(String shippingAgentCode) {
		this.shippingAgentCode = shippingAgentCode;
	}

	public String getShippingAgentName() {
		return shippingAgentName;
	}

	public void setShippingAgentName(String shippingAgentName) {
		this.shippingAgentName = shippingAgentName;
	}

	public String getShippingAgentDescription() {
		return shippingAgentDescription;
	}

	public void setShippingAgentDescription(String shippingAgentDescription) {
		this.shippingAgentDescription = shippingAgentDescription;
	}

	public ArrayList<DocumentsEntity> getDocumentsList() {
		return documentsList;
	}

	public void setDocumentsList(ArrayList<DocumentsEntity> documentsList) {
		this.documentsList = documentsList;
	}

	@Override
	public String toString() {
		return "RefShippingAgentsEntity{" +
			(shippingAgentCode != null ? " shippingAgentCode=" + shippingAgentCode + "," : "") +
			(shippingAgentName != null ? " shippingAgentName=" + shippingAgentName + "," : "") +
			(shippingAgentDescription != null ? " shippingAgentDescription=" + shippingAgentDescription + "," : "") +
			(documentsList != null ? " documentsList=" + documentsList + "," : "") +
			"}";
	}

}