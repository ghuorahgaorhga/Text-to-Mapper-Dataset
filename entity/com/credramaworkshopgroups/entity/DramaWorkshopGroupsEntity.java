package com.credramaworkshopgroups.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DramaWorkshopGroupsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int workshopGroupId;

	private int addressId;

	private String currencyCode;

	private String marketingRegionCode;

	private String storeName;

	private String storePhone;

	private String storeEmailAddress;

	private String otherDetails;

	private AddressesEntity addressesEntity;

	private ArrayList<BookingsEntity> bookingsList;

	private ArrayList<ServicesEntity> servicesList;

	public int getWorkshopGroupId() {
		return workshopGroupId;
	}

	public void setWorkshopGroupId(int workshopGroupId) {
		this.workshopGroupId = workshopGroupId;
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public String getMarketingRegionCode() {
		return marketingRegionCode;
	}

	public void setMarketingRegionCode(String marketingRegionCode) {
		this.marketingRegionCode = marketingRegionCode;
	}

	public String getStoreName() {
		return storeName;
	}

	public void setStoreName(String storeName) {
		this.storeName = storeName;
	}

	public String getStorePhone() {
		return storePhone;
	}

	public void setStorePhone(String storePhone) {
		this.storePhone = storePhone;
	}

	public String getStoreEmailAddress() {
		return storeEmailAddress;
	}

	public void setStoreEmailAddress(String storeEmailAddress) {
		this.storeEmailAddress = storeEmailAddress;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	public ArrayList<BookingsEntity> getBookingsList() {
		return bookingsList;
	}

	public void setBookingsList(ArrayList<BookingsEntity> bookingsList) {
		this.bookingsList = bookingsList;
	}

	public ArrayList<ServicesEntity> getServicesList() {
		return servicesList;
	}

	public void setServicesList(ArrayList<ServicesEntity> servicesList) {
		this.servicesList = servicesList;
	}

	@Override
	public String toString() {
		return "DramaWorkshopGroupsEntity{" +
			(workshopGroupId != 0 ? "workshopGroupId=" + workshopGroupId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(currencyCode != null ? " currencyCode=" + currencyCode + "," : "") +
			(marketingRegionCode != null ? " marketingRegionCode=" + marketingRegionCode + "," : "") +
			(storeName != null ? " storeName=" + storeName + "," : "") +
			(storePhone != null ? " storePhone=" + storePhone + "," : "") +
			(storeEmailAddress != null ? " storeEmailAddress=" + storeEmailAddress + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(bookingsList != null ? " bookingsList=" + bookingsList + "," : "") +
			(servicesList != null ? " servicesList=" + servicesList + "," : "") +
			"}";
	}

}