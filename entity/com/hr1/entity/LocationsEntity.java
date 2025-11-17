package com.hr1.entity;

import java.io.Serializable;
import java.util.ArrayList;

public class LocationsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double locationId;

	private String streetAddress;

	private String postalCode;

	private String city;

	private String stateProvince;

	private String countryId;

	private CountriesEntity countriesEntity;

	private ArrayList<DepartmentsEntity> departmentsList;

	public Double getLocationId() {
		return locationId;
	}

	public void setLocationId(Double locationId) {
		this.locationId = locationId;
	}

	public String getStreetAddress() {
		return streetAddress;
	}

	public void setStreetAddress(String streetAddress) {
		this.streetAddress = streetAddress;
	}

	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getStateProvince() {
		return stateProvince;
	}

	public void setStateProvince(String stateProvince) {
		this.stateProvince = stateProvince;
	}

	public String getCountryId() {
		return countryId;
	}

	public void setCountryId(String countryId) {
		this.countryId = countryId;
	}

	public CountriesEntity getCountriesEntity() {
		return countriesEntity;
	}

	public void setCountriesEntity(CountriesEntity countriesEntity) {
		this.countriesEntity = countriesEntity;
	}

	public ArrayList<DepartmentsEntity> getDepartmentsList() {
		return departmentsList;
	}

	public void setDepartmentsList(ArrayList<DepartmentsEntity> departmentsList) {
		this.departmentsList = departmentsList;
	}

	@Override
	public String toString() {
		return "LocationsEntity{" +
			(locationId != null ? " locationId=" + locationId + "," : "") +
			(streetAddress != null ? " streetAddress=" + streetAddress + "," : "") +
			(postalCode != null ? " postalCode=" + postalCode + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(stateProvince != null ? " stateProvince=" + stateProvince + "," : "") +
			(countryId != null ? " countryId=" + countryId + "," : "") +
			(countriesEntity != null ? " countriesEntity=" + countriesEntity + "," : "") +
			(departmentsList != null ? " departmentsList=" + departmentsList + "," : "") +
			"}";
	}

}