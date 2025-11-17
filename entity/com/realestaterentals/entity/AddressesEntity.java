package com.realestaterentals.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int addressId;

	private String line1NumberBuilding;

	private String line2NumberStreet;

	private String line3AreaLocality;

	private String townCity;

	private String zipPostcode;

	private String countyStateProvince;

	private String country;

	private String otherAddressDetails;

	private ArrayList<PropertiesEntity> propertiesList;

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getLine1NumberBuilding() {
		return line1NumberBuilding;
	}

	public void setLine1NumberBuilding(String line1NumberBuilding) {
		this.line1NumberBuilding = line1NumberBuilding;
	}

	public String getLine2NumberStreet() {
		return line2NumberStreet;
	}

	public void setLine2NumberStreet(String line2NumberStreet) {
		this.line2NumberStreet = line2NumberStreet;
	}

	public String getLine3AreaLocality() {
		return line3AreaLocality;
	}

	public void setLine3AreaLocality(String line3AreaLocality) {
		this.line3AreaLocality = line3AreaLocality;
	}

	public String getTownCity() {
		return townCity;
	}

	public void setTownCity(String townCity) {
		this.townCity = townCity;
	}

	public String getZipPostcode() {
		return zipPostcode;
	}

	public void setZipPostcode(String zipPostcode) {
		this.zipPostcode = zipPostcode;
	}

	public String getCountyStateProvince() {
		return countyStateProvince;
	}

	public void setCountyStateProvince(String countyStateProvince) {
		this.countyStateProvince = countyStateProvince;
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

	public ArrayList<PropertiesEntity> getPropertiesList() {
		return propertiesList;
	}

	public void setPropertiesList(ArrayList<PropertiesEntity> propertiesList) {
		this.propertiesList = propertiesList;
	}

	@Override
	public String toString() {
		return "AddressesEntity{" +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(line1NumberBuilding != null ? " line1NumberBuilding=" + line1NumberBuilding + "," : "") +
			(line2NumberStreet != null ? " line2NumberStreet=" + line2NumberStreet + "," : "") +
			(line3AreaLocality != null ? " line3AreaLocality=" + line3AreaLocality + "," : "") +
			(townCity != null ? " townCity=" + townCity + "," : "") +
			(zipPostcode != null ? " zipPostcode=" + zipPostcode + "," : "") +
			(countyStateProvince != null ? " countyStateProvince=" + countyStateProvince + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(otherAddressDetails != null ? " otherAddressDetails=" + otherAddressDetails + "," : "") +
			(propertiesList != null ? " propertiesList=" + propertiesList + "," : "") +
			"}";
	}

}