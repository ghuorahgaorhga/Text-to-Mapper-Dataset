package com.studentassessment.entity;

import java.io.Serializable;

public class AddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int addressId;

	private String line1;

	private String line2;

	private String city;

	private String zipPostcode;

	private String stateProvinceCounty;

	private String country;

	private PeopleAddressesEntity peopleAddressesEntity;

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getLine1() {
		return line1;
	}

	public void setLine1(String line1) {
		this.line1 = line1;
	}

	public String getLine2() {
		return line2;
	}

	public void setLine2(String line2) {
		this.line2 = line2;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getZipPostcode() {
		return zipPostcode;
	}

	public void setZipPostcode(String zipPostcode) {
		this.zipPostcode = zipPostcode;
	}

	public String getStateProvinceCounty() {
		return stateProvinceCounty;
	}

	public void setStateProvinceCounty(String stateProvinceCounty) {
		this.stateProvinceCounty = stateProvinceCounty;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public PeopleAddressesEntity getPeopleAddressesEntity() {
		return peopleAddressesEntity;
	}

	public void setPeopleAddressesEntity(PeopleAddressesEntity peopleAddressesEntity) {
		this.peopleAddressesEntity = peopleAddressesEntity;
	}

	@Override
	public String toString() {
		return "AddressesEntity{" +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(line1 != null ? " line1=" + line1 + "," : "") +
			(line2 != null ? " line2=" + line2 + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(zipPostcode != null ? " zipPostcode=" + zipPostcode + "," : "") +
			(stateProvinceCounty != null ? " stateProvinceCounty=" + stateProvinceCounty + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(peopleAddressesEntity != null ? " peopleAddressesEntity=" + peopleAddressesEntity + "," : "") +
			"}";
	}

}