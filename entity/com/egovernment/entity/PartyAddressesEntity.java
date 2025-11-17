package com.egovernment.entity;

import java.io.Serializable;

public class PartyAddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int partyId;

	private int addressId;

	private String dateAddressFrom;

	private String addressTypeCode;

	private String dateAddressTo;

	private PartiesEntity partiesEntity;

	private AddressesEntity addressesEntity;

	public int getPartyId() {
		return partyId;
	}

	public void setPartyId(int partyId) {
		this.partyId = partyId;
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getDateAddressFrom() {
		return dateAddressFrom;
	}

	public void setDateAddressFrom(String dateAddressFrom) {
		this.dateAddressFrom = dateAddressFrom;
	}

	public String getAddressTypeCode() {
		return addressTypeCode;
	}

	public void setAddressTypeCode(String addressTypeCode) {
		this.addressTypeCode = addressTypeCode;
	}

	public String getDateAddressTo() {
		return dateAddressTo;
	}

	public void setDateAddressTo(String dateAddressTo) {
		this.dateAddressTo = dateAddressTo;
	}

	public PartiesEntity getPartiesEntity() {
		return partiesEntity;
	}

	public void setPartiesEntity(PartiesEntity partiesEntity) {
		this.partiesEntity = partiesEntity;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	@Override
	public String toString() {
		return "PartyAddressesEntity{" +
			(partyId != 0 ? "partyId=" + partyId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(dateAddressFrom != null ? " dateAddressFrom=" + dateAddressFrom + "," : "") +
			(addressTypeCode != null ? " addressTypeCode=" + addressTypeCode + "," : "") +
			(dateAddressTo != null ? " dateAddressTo=" + dateAddressTo + "," : "") +
			(partiesEntity != null ? " partiesEntity=" + partiesEntity + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			"}";
	}

}