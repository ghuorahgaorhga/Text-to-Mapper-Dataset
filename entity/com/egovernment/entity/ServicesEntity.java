package com.egovernment.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ServicesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int serviceId;

	private String serviceTypeCode;

	private String serviceName;

	private String serviceDescriptio;

	private FormsEntity formsEntity;

	private ArrayList<PartyServicesEntity> partyServicesList;

	public int getServiceId() {
		return serviceId;
	}

	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}

	public String getServiceTypeCode() {
		return serviceTypeCode;
	}

	public void setServiceTypeCode(String serviceTypeCode) {
		this.serviceTypeCode = serviceTypeCode;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String getServiceDescriptio() {
		return serviceDescriptio;
	}

	public void setServiceDescriptio(String serviceDescriptio) {
		this.serviceDescriptio = serviceDescriptio;
	}

	public FormsEntity getFormsEntity() {
		return formsEntity;
	}

	public void setFormsEntity(FormsEntity formsEntity) {
		this.formsEntity = formsEntity;
	}

	public ArrayList<PartyServicesEntity> getPartyServicesList() {
		return partyServicesList;
	}

	public void setPartyServicesList(ArrayList<PartyServicesEntity> partyServicesList) {
		this.partyServicesList = partyServicesList;
	}

	@Override
	public String toString() {
		return "ServicesEntity{" +
			(serviceId != 0 ? "serviceId=" + serviceId + "," : "") +
			(serviceTypeCode != null ? " serviceTypeCode=" + serviceTypeCode + "," : "") +
			(serviceName != null ? " serviceName=" + serviceName + "," : "") +
			(serviceDescriptio != null ? " serviceDescriptio=" + serviceDescriptio + "," : "") +
			(formsEntity != null ? " formsEntity=" + formsEntity + "," : "") +
			(partyServicesList != null ? " partyServicesList=" + partyServicesList + "," : "") +
			"}";
	}

}