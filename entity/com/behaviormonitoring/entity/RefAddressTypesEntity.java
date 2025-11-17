package com.behaviormonitoring.entity;

import java.io.Serializable;

public class RefAddressTypesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String addressTypeCode;

	private String addressTypeDescription;

	public String getAddressTypeCode() {
		return addressTypeCode;
	}

	public void setAddressTypeCode(String addressTypeCode) {
		this.addressTypeCode = addressTypeCode;
	}

	public String getAddressTypeDescription() {
		return addressTypeDescription;
	}

	public void setAddressTypeDescription(String addressTypeDescription) {
		this.addressTypeDescription = addressTypeDescription;
	}

	@Override
	public String toString() {
		return "RefAddressTypesEntity{" +
			(addressTypeCode != null ? " addressTypeCode=" + addressTypeCode + "," : "") +
			(addressTypeDescription != null ? " addressTypeDescription=" + addressTypeDescription + "," : "") +
			"}";
	}

}