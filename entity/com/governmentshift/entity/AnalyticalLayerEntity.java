package com.governmentshift.entity;

import java.io.Serializable;

public class AnalyticalLayerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int analyticalId;

	private String customersAndServicesId;

	private String patternRecognition;

	private String analyticalLayerTypeCode;

	private CustomersAndServicesEntity customersAndServicesEntity;

	public int getAnalyticalId() {
		return analyticalId;
	}

	public void setAnalyticalId(int analyticalId) {
		this.analyticalId = analyticalId;
	}

	public String getCustomersAndServicesId() {
		return customersAndServicesId;
	}

	public void setCustomersAndServicesId(String customersAndServicesId) {
		this.customersAndServicesId = customersAndServicesId;
	}

	public String getPatternRecognition() {
		return patternRecognition;
	}

	public void setPatternRecognition(String patternRecognition) {
		this.patternRecognition = patternRecognition;
	}

	public String getAnalyticalLayerTypeCode() {
		return analyticalLayerTypeCode;
	}

	public void setAnalyticalLayerTypeCode(String analyticalLayerTypeCode) {
		this.analyticalLayerTypeCode = analyticalLayerTypeCode;
	}

	public CustomersAndServicesEntity getCustomersAndServicesEntity() {
		return customersAndServicesEntity;
	}

	public void setCustomersAndServicesEntity(CustomersAndServicesEntity customersAndServicesEntity) {
		this.customersAndServicesEntity = customersAndServicesEntity;
	}

	@Override
	public String toString() {
		return "AnalyticalLayerEntity{" +
			(analyticalId != 0 ? "analyticalId=" + analyticalId + "," : "") +
			(customersAndServicesId != null ? " customersAndServicesId=" + customersAndServicesId + "," : "") +
			(patternRecognition != null ? " patternRecognition=" + patternRecognition + "," : "") +
			(analyticalLayerTypeCode != null ? " analyticalLayerTypeCode=" + analyticalLayerTypeCode + "," : "") +
			(customersAndServicesEntity != null ? " customersAndServicesEntity=" + customersAndServicesEntity + "," : "") +
			"}";
	}

}