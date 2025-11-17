package com.realestaterentals.entity;

import java.io.Serializable;

public class RoomsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int propertyId;

	private String roomNumber;

	private String roomTypeCode;

	private String roomSize;

	private String otherRoomDetails;

	private RefRoomTypesEntity refRoomTypesEntity;

	private PropertiesEntity propertiesEntity;

	public int getPropertyId() {
		return propertyId;
	}

	public void setPropertyId(int propertyId) {
		this.propertyId = propertyId;
	}

	public String getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(String roomNumber) {
		this.roomNumber = roomNumber;
	}

	public String getRoomTypeCode() {
		return roomTypeCode;
	}

	public void setRoomTypeCode(String roomTypeCode) {
		this.roomTypeCode = roomTypeCode;
	}

	public String getRoomSize() {
		return roomSize;
	}

	public void setRoomSize(String roomSize) {
		this.roomSize = roomSize;
	}

	public String getOtherRoomDetails() {
		return otherRoomDetails;
	}

	public void setOtherRoomDetails(String otherRoomDetails) {
		this.otherRoomDetails = otherRoomDetails;
	}

	public RefRoomTypesEntity getRefRoomTypesEntity() {
		return refRoomTypesEntity;
	}

	public void setRefRoomTypesEntity(RefRoomTypesEntity refRoomTypesEntity) {
		this.refRoomTypesEntity = refRoomTypesEntity;
	}

	public PropertiesEntity getPropertiesEntity() {
		return propertiesEntity;
	}

	public void setPropertiesEntity(PropertiesEntity propertiesEntity) {
		this.propertiesEntity = propertiesEntity;
	}

	@Override
	public String toString() {
		return "RoomsEntity{" +
			(propertyId != 0 ? "propertyId=" + propertyId + "," : "") +
			(roomNumber != null ? " roomNumber=" + roomNumber + "," : "") +
			(roomTypeCode != null ? " roomTypeCode=" + roomTypeCode + "," : "") +
			(roomSize != null ? " roomSize=" + roomSize + "," : "") +
			(otherRoomDetails != null ? " otherRoomDetails=" + otherRoomDetails + "," : "") +
			(refRoomTypesEntity != null ? " refRoomTypesEntity=" + refRoomTypesEntity + "," : "") +
			(propertiesEntity != null ? " propertiesEntity=" + propertiesEntity + "," : "") +
			"}";
	}

}