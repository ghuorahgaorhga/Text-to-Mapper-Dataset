package com.credramaworkshopgroups.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String addressId;

	private String line1;

	private String line2;

	private String cityTown;

	private String stateCounty;

	private String otherDetails;

	private ArrayList<ClientsEntity> clientsList;

	private ArrayList<DramaWorkshopGroupsEntity> dramaWorkshopGroupsList;

	private ArrayList<PerformersEntity> performersList;

	private ArrayList<CustomersEntity> customersList;

	private ArrayList<StoresEntity> storesList;

	public String getAddressId() {
		return addressId;
	}

	public void setAddressId(String addressId) {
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

	public String getCityTown() {
		return cityTown;
	}

	public void setCityTown(String cityTown) {
		this.cityTown = cityTown;
	}

	public String getStateCounty() {
		return stateCounty;
	}

	public void setStateCounty(String stateCounty) {
		this.stateCounty = stateCounty;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ArrayList<ClientsEntity> getClientsList() {
		return clientsList;
	}

	public void setClientsList(ArrayList<ClientsEntity> clientsList) {
		this.clientsList = clientsList;
	}

	public ArrayList<DramaWorkshopGroupsEntity> getDramaWorkshopGroupsList() {
		return dramaWorkshopGroupsList;
	}

	public void setDramaWorkshopGroupsList(ArrayList<DramaWorkshopGroupsEntity> dramaWorkshopGroupsList) {
		this.dramaWorkshopGroupsList = dramaWorkshopGroupsList;
	}

	public ArrayList<PerformersEntity> getPerformersList() {
		return performersList;
	}

	public void setPerformersList(ArrayList<PerformersEntity> performersList) {
		this.performersList = performersList;
	}

	public ArrayList<CustomersEntity> getCustomersList() {
		return customersList;
	}

	public void setCustomersList(ArrayList<CustomersEntity> customersList) {
		this.customersList = customersList;
	}

	public ArrayList<StoresEntity> getStoresList() {
		return storesList;
	}

	public void setStoresList(ArrayList<StoresEntity> storesList) {
		this.storesList = storesList;
	}

	@Override
	public String toString() {
		return "AddressesEntity{" +
			(addressId != null ? " addressId=" + addressId + "," : "") +
			(line1 != null ? " line1=" + line1 + "," : "") +
			(line2 != null ? " line2=" + line2 + "," : "") +
			(cityTown != null ? " cityTown=" + cityTown + "," : "") +
			(stateCounty != null ? " stateCounty=" + stateCounty + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(clientsList != null ? " clientsList=" + clientsList + "," : "") +
			(dramaWorkshopGroupsList != null ? " dramaWorkshopGroupsList=" + dramaWorkshopGroupsList + "," : "") +
			(performersList != null ? " performersList=" + performersList + "," : "") +
			(customersList != null ? " customersList=" + customersList + "," : "") +
			(storesList != null ? " storesList=" + storesList + "," : "") +
			"}";
	}

}