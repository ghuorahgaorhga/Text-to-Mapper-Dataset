package com.egovernment.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class FormsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int formId;

	private String formTypeCode;

	private int serviceId;

	private String formNumber;

	private String formName;

	private String formDescription;

	private ServicesEntity servicesEntity;

	private ArrayList<PartyFormsEntity> partyFormsList;

	public int getFormId() {
		return formId;
	}

	public void setFormId(int formId) {
		this.formId = formId;
	}

	public String getFormTypeCode() {
		return formTypeCode;
	}

	public void setFormTypeCode(String formTypeCode) {
		this.formTypeCode = formTypeCode;
	}

	public int getServiceId() {
		return serviceId;
	}

	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}

	public String getFormNumber() {
		return formNumber;
	}

	public void setFormNumber(String formNumber) {
		this.formNumber = formNumber;
	}

	public String getFormName() {
		return formName;
	}

	public void setFormName(String formName) {
		this.formName = formName;
	}

	public String getFormDescription() {
		return formDescription;
	}

	public void setFormDescription(String formDescription) {
		this.formDescription = formDescription;
	}

	public ServicesEntity getServicesEntity() {
		return servicesEntity;
	}

	public void setServicesEntity(ServicesEntity servicesEntity) {
		this.servicesEntity = servicesEntity;
	}

	public ArrayList<PartyFormsEntity> getPartyFormsList() {
		return partyFormsList;
	}

	public void setPartyFormsList(ArrayList<PartyFormsEntity> partyFormsList) {
		this.partyFormsList = partyFormsList;
	}

	@Override
	public String toString() {
		return "FormsEntity{" +
			(formId != 0 ? "formId=" + formId + "," : "") +
			(formTypeCode != null ? " formTypeCode=" + formTypeCode + "," : "") +
			(serviceId != 0 ? "serviceId=" + serviceId + "," : "") +
			(formNumber != null ? " formNumber=" + formNumber + "," : "") +
			(formName != null ? " formName=" + formName + "," : "") +
			(formDescription != null ? " formDescription=" + formDescription + "," : "") +
			(servicesEntity != null ? " servicesEntity=" + servicesEntity + "," : "") +
			(partyFormsList != null ? " partyFormsList=" + partyFormsList + "," : "") +
			"}";
	}

}