package com.customerdeliveries.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int addressId;

	private String addressDetails;

	private String city;

	private String zipPostcode;

	private String stateProvinceCounty;

	private String country;

	private ArrayList<CustomerAddressesEntity> customerAddressesList;

	private ArrayList<DeliveryRouteLocationsEntity> deliveryRouteLocationsList;

	private ArrayList<EmployeesEntity> employeesList;

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getAddressDetails() {
		return addressDetails;
	}

	public void setAddressDetails(String addressDetails) {
		this.addressDetails = addressDetails;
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

	public ArrayList<CustomerAddressesEntity> getCustomerAddressesList() {
		return customerAddressesList;
	}

	public void setCustomerAddressesList(ArrayList<CustomerAddressesEntity> customerAddressesList) {
		this.customerAddressesList = customerAddressesList;
	}

	public ArrayList<DeliveryRouteLocationsEntity> getDeliveryRouteLocationsList() {
		return deliveryRouteLocationsList;
	}

	public void setDeliveryRouteLocationsList(ArrayList<DeliveryRouteLocationsEntity> deliveryRouteLocationsList) {
		this.deliveryRouteLocationsList = deliveryRouteLocationsList;
	}

	public ArrayList<EmployeesEntity> getEmployeesList() {
		return employeesList;
	}

	public void setEmployeesList(ArrayList<EmployeesEntity> employeesList) {
		this.employeesList = employeesList;
	}

	@Override
	public String toString() {
		return "AddressesEntity{" +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(addressDetails != null ? " addressDetails=" + addressDetails + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(zipPostcode != null ? " zipPostcode=" + zipPostcode + "," : "") +
			(stateProvinceCounty != null ? " stateProvinceCounty=" + stateProvinceCounty + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(customerAddressesList != null ? " customerAddressesList=" + customerAddressesList + "," : "") +
			(deliveryRouteLocationsList != null ? " deliveryRouteLocationsList=" + deliveryRouteLocationsList + "," : "") +
			(employeesList != null ? " employeesList=" + employeesList + "," : "") +
			"}";
	}

}