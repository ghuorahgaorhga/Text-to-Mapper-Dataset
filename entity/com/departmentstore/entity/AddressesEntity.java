package com.departmentstore.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int addressId;

	private String addressDetails;

	private SupplierAddressesEntity supplierAddressesEntity;

	private ArrayList<CustomerAddressesEntity> customerAddressesList;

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

	public SupplierAddressesEntity getSupplierAddressesEntity() {
		return supplierAddressesEntity;
	}

	public void setSupplierAddressesEntity(SupplierAddressesEntity supplierAddressesEntity) {
		this.supplierAddressesEntity = supplierAddressesEntity;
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
			(addressDetails != null ? " addressDetails=" + addressDetails + "," : "") +
			(supplierAddressesEntity != null ? " supplierAddressesEntity=" + supplierAddressesEntity + "," : "") +
			(customerAddressesList != null ? " customerAddressesList=" + customerAddressesList + "," : "") +
			"}";
	}

}