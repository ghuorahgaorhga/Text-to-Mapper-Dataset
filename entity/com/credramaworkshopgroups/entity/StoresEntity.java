package com.credramaworkshopgroups.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StoresEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String storeId;

	private int addressId;

	private String marketingRegionCode;

	private String storeName;

	private String storePhone;

	private String storeEmailAddress;

	private String otherDetails;

	private MarketingRegionsEntity marketingRegionsEntity;

	private AddressesEntity addressesEntity;

	private ArrayList<CustomerOrdersEntity> customerOrdersList;

	public String getStoreId() {
		return storeId;
	}

	public void setStoreId(String storeId) {
		this.storeId = storeId;
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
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

	public MarketingRegionsEntity getMarketingRegionsEntity() {
		return marketingRegionsEntity;
	}

	public void setMarketingRegionsEntity(MarketingRegionsEntity marketingRegionsEntity) {
		this.marketingRegionsEntity = marketingRegionsEntity;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	public ArrayList<CustomerOrdersEntity> getCustomerOrdersList() {
		return customerOrdersList;
	}

	public void setCustomerOrdersList(ArrayList<CustomerOrdersEntity> customerOrdersList) {
		this.customerOrdersList = customerOrdersList;
	}

	@Override
	public String toString() {
		return "StoresEntity{" +
			(storeId != null ? " storeId=" + storeId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(marketingRegionCode != null ? " marketingRegionCode=" + marketingRegionCode + "," : "") +
			(storeName != null ? " storeName=" + storeName + "," : "") +
			(storePhone != null ? " storePhone=" + storePhone + "," : "") +
			(storeEmailAddress != null ? " storeEmailAddress=" + storeEmailAddress + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(marketingRegionsEntity != null ? " marketingRegionsEntity=" + marketingRegionsEntity + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(customerOrdersList != null ? " customerOrdersList=" + customerOrdersList + "," : "") +
			"}";
	}

}