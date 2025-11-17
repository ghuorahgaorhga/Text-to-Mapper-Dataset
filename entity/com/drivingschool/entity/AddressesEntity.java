package com.drivingschool.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int addressId;

	private String line1NumberBuilding;

	private String city;

	private String zipPostcode;

	private String stateProvinceCounty;

	private String country;

	private ArrayList<StaffEntity> staffList;

	private ArrayList<CustomersEntity> customersList;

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

	public ArrayList<StaffEntity> getStaffList() {
		return staffList;
	}

	public void setStaffList(ArrayList<StaffEntity> staffList) {
		this.staffList = staffList;
	}

	public ArrayList<CustomersEntity> getCustomersList() {
		return customersList;
	}

	public void setCustomersList(ArrayList<CustomersEntity> customersList) {
		this.customersList = customersList;
	}

	@Override
	public String toString() {
		return "AddressesEntity{" +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(line1NumberBuilding != null ? " line1NumberBuilding=" + line1NumberBuilding + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(zipPostcode != null ? " zipPostcode=" + zipPostcode + "," : "") +
			(stateProvinceCounty != null ? " stateProvinceCounty=" + stateProvinceCounty + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(staffList != null ? " staffList=" + staffList + "," : "") +
			(customersList != null ? " customersList=" + customersList + "," : "") +
			"}";
	}

}