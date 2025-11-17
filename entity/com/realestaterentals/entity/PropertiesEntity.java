package com.realestaterentals.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PropertiesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int propertyId;

	private int propertyAddressId;

	private int ownerUserId;

	private String propertyTypeCode;

	private String dateOnMarket;

	private String dateOffMarket;

	private String propertyName;

	private String propertyDescription;

	private String garageYn;

	private String parkingLots;

	private String roomCount;

	private Double vendorRequestedPrice;

	private Double priceMin;

	private Double priceMax;

	private String otherPropertyDetails;

	private RefPropertyTypesEntity refPropertyTypesEntity;

	private AddressesEntity addressesEntity;

	private UsersEntity usersEntity;

	private ArrayList<PropertyFeaturesEntity> propertyFeaturesList;

	private ArrayList<PropertyPhotosEntity> propertyPhotosList;

	private ArrayList<RoomsEntity> roomsList;

	private ArrayList<UserPropertyHistoryEntity> userPropertyHistoryList;

	public int getPropertyId() {
		return propertyId;
	}

	public void setPropertyId(int propertyId) {
		this.propertyId = propertyId;
	}

	public int getPropertyAddressId() {
		return propertyAddressId;
	}

	public void setPropertyAddressId(int propertyAddressId) {
		this.propertyAddressId = propertyAddressId;
	}

	public int getOwnerUserId() {
		return ownerUserId;
	}

	public void setOwnerUserId(int ownerUserId) {
		this.ownerUserId = ownerUserId;
	}

	public String getPropertyTypeCode() {
		return propertyTypeCode;
	}

	public void setPropertyTypeCode(String propertyTypeCode) {
		this.propertyTypeCode = propertyTypeCode;
	}

	public String getDateOnMarket() {
		return dateOnMarket;
	}

	public void setDateOnMarket(String dateOnMarket) {
		this.dateOnMarket = dateOnMarket;
	}

	public String getDateOffMarket() {
		return dateOffMarket;
	}

	public void setDateOffMarket(String dateOffMarket) {
		this.dateOffMarket = dateOffMarket;
	}

	public String getPropertyName() {
		return propertyName;
	}

	public void setPropertyName(String propertyName) {
		this.propertyName = propertyName;
	}

	public String getPropertyDescription() {
		return propertyDescription;
	}

	public void setPropertyDescription(String propertyDescription) {
		this.propertyDescription = propertyDescription;
	}

	public String getGarageYn() {
		return garageYn;
	}

	public void setGarageYn(String garageYn) {
		this.garageYn = garageYn;
	}

	public String getParkingLots() {
		return parkingLots;
	}

	public void setParkingLots(String parkingLots) {
		this.parkingLots = parkingLots;
	}

	public String getRoomCount() {
		return roomCount;
	}

	public void setRoomCount(String roomCount) {
		this.roomCount = roomCount;
	}

	public Double getVendorRequestedPrice() {
		return vendorRequestedPrice;
	}

	public void setVendorRequestedPrice(Double vendorRequestedPrice) {
		this.vendorRequestedPrice = vendorRequestedPrice;
	}

	public Double getPriceMin() {
		return priceMin;
	}

	public void setPriceMin(Double priceMin) {
		this.priceMin = priceMin;
	}

	public Double getPriceMax() {
		return priceMax;
	}

	public void setPriceMax(Double priceMax) {
		this.priceMax = priceMax;
	}

	public String getOtherPropertyDetails() {
		return otherPropertyDetails;
	}

	public void setOtherPropertyDetails(String otherPropertyDetails) {
		this.otherPropertyDetails = otherPropertyDetails;
	}

	public RefPropertyTypesEntity getRefPropertyTypesEntity() {
		return refPropertyTypesEntity;
	}

	public void setRefPropertyTypesEntity(RefPropertyTypesEntity refPropertyTypesEntity) {
		this.refPropertyTypesEntity = refPropertyTypesEntity;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	public UsersEntity getUsersEntity() {
		return usersEntity;
	}

	public void setUsersEntity(UsersEntity usersEntity) {
		this.usersEntity = usersEntity;
	}

	public ArrayList<PropertyFeaturesEntity> getPropertyFeaturesList() {
		return propertyFeaturesList;
	}

	public void setPropertyFeaturesList(ArrayList<PropertyFeaturesEntity> propertyFeaturesList) {
		this.propertyFeaturesList = propertyFeaturesList;
	}

	public ArrayList<PropertyPhotosEntity> getPropertyPhotosList() {
		return propertyPhotosList;
	}

	public void setPropertyPhotosList(ArrayList<PropertyPhotosEntity> propertyPhotosList) {
		this.propertyPhotosList = propertyPhotosList;
	}

	public ArrayList<RoomsEntity> getRoomsList() {
		return roomsList;
	}

	public void setRoomsList(ArrayList<RoomsEntity> roomsList) {
		this.roomsList = roomsList;
	}

	public ArrayList<UserPropertyHistoryEntity> getUserPropertyHistoryList() {
		return userPropertyHistoryList;
	}

	public void setUserPropertyHistoryList(ArrayList<UserPropertyHistoryEntity> userPropertyHistoryList) {
		this.userPropertyHistoryList = userPropertyHistoryList;
	}

	@Override
	public String toString() {
		return "PropertiesEntity{" +
			(propertyId != 0 ? "propertyId=" + propertyId + "," : "") +
			(propertyAddressId != 0 ? "propertyAddressId=" + propertyAddressId + "," : "") +
			(ownerUserId != 0 ? "ownerUserId=" + ownerUserId + "," : "") +
			(propertyTypeCode != null ? " propertyTypeCode=" + propertyTypeCode + "," : "") +
			(dateOnMarket != null ? " dateOnMarket=" + dateOnMarket + "," : "") +
			(dateOffMarket != null ? " dateOffMarket=" + dateOffMarket + "," : "") +
			(propertyName != null ? " propertyName=" + propertyName + "," : "") +
			(propertyDescription != null ? " propertyDescription=" + propertyDescription + "," : "") +
			(garageYn != null ? " garageYn=" + garageYn + "," : "") +
			(parkingLots != null ? " parkingLots=" + parkingLots + "," : "") +
			(roomCount != null ? " roomCount=" + roomCount + "," : "") +
			(vendorRequestedPrice != null ? " vendorRequestedPrice=" + vendorRequestedPrice + "," : "") +
			(priceMin != null ? " priceMin=" + priceMin + "," : "") +
			(priceMax != null ? " priceMax=" + priceMax + "," : "") +
			(otherPropertyDetails != null ? " otherPropertyDetails=" + otherPropertyDetails + "," : "") +
			(refPropertyTypesEntity != null ? " refPropertyTypesEntity=" + refPropertyTypesEntity + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(usersEntity != null ? " usersEntity=" + usersEntity + "," : "") +
			(propertyFeaturesList != null ? " propertyFeaturesList=" + propertyFeaturesList + "," : "") +
			(propertyPhotosList != null ? " propertyPhotosList=" + propertyPhotosList + "," : "") +
			(roomsList != null ? " roomsList=" + roomsList + "," : "") +
			(userPropertyHistoryList != null ? " userPropertyHistoryList=" + userPropertyHistoryList + "," : "") +
			"}";
	}

}