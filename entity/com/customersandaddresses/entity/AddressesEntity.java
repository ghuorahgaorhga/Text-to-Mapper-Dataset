package com.customersandaddresses.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int addressId;

	private String addressContent;

	private String city;

	private String zipPostcode;

	private String stateProvinceCounty;

	private String country;

	private String otherAddressDetails;

	private ArrayList<CustomerAddressesEntity> customerAddressesList;

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getAddressContent() {
		return addressContent;
	}

	public void setAddressContent(String addressContent) {
		this.addressContent = addressContent;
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

	public String getOtherAddressDetails() {
		return otherAddressDetails;
	}

	public void setOtherAddressDetails(String otherAddressDetails) {
		this.otherAddressDetails = otherAddressDetails;
	}

	public ArrayList<CustomerAddressesEntity> getCustomerAddressesList() {
		return customerAddressesList;
	}

	public void setCustomerAddressesList(ArrayList<CustomerAddressesEntity> customerAddressesList) {
		this.customerAddressesList = customerAddressesList;
	}

	@Override
	public String toString() {
		return "AddressesEntity{" +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(addressContent != null ? " addressContent=" + addressContent + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(zipPostcode != null ? " zipPostcode=" + zipPostcode + "," : "") +
			(stateProvinceCounty != null ? " stateProvinceCounty=" + stateProvinceCounty + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(otherAddressDetails != null ? " otherAddressDetails=" + otherAddressDetails + "," : "") +
			(customerAddressesList != null ? " customerAddressesList=" + customerAddressesList + "," : "") +
			"}";
	}

}