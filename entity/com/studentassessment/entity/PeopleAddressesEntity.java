package com.studentassessment.entity;

import java.io.Serializable;

public class PeopleAddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int personAddressId;

	private int personId;

	private int addressId;

	private String dateFrom;

	private String dateTo;

	private AddressesEntity addressesEntity;

	private PeopleEntity peopleEntity;

	public int getPersonAddressId() {
		return personAddressId;
	}

	public void setPersonAddressId(int personAddressId) {
		this.personAddressId = personAddressId;
	}

	public int getPersonId() {
		return personId;
	}

	public void setPersonId(int personId) {
		this.personId = personId;
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(String dateFrom) {
		this.dateFrom = dateFrom;
	}

	public String getDateTo() {
		return dateTo;
	}

	public void setDateTo(String dateTo) {
		this.dateTo = dateTo;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	public PeopleEntity getPeopleEntity() {
		return peopleEntity;
	}

	public void setPeopleEntity(PeopleEntity peopleEntity) {
		this.peopleEntity = peopleEntity;
	}

	@Override
	public String toString() {
		return "PeopleAddressesEntity{" +
			(personAddressId != 0 ? "personAddressId=" + personAddressId + "," : "") +
			(personId != 0 ? "personId=" + personId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(dateFrom != null ? " dateFrom=" + dateFrom + "," : "") +
			(dateTo != null ? " dateTo=" + dateTo + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(peopleEntity != null ? " peopleEntity=" + peopleEntity + "," : "") +
			"}";
	}

}