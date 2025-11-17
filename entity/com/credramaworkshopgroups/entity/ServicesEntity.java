package com.credramaworkshopgroups.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ServicesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int serviceId;

	private String serviceTypeCode;

	private int workshopGroupId;

	private String productDescription;

	private String productName;

	private Double productPrice;

	private String otherProductServiceDetails;

	private RefServiceTypesEntity refServiceTypesEntity;

	private DramaWorkshopGroupsEntity dramaWorkshopGroupsEntity;

	private ArrayList<BookingsEntity> bookingsList;

	public int getServiceId() {
		return serviceId;
	}

	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}

	public String getServiceTypeCode() {
		return serviceTypeCode;
	}

	public void setServiceTypeCode(String serviceTypeCode) {
		this.serviceTypeCode = serviceTypeCode;
	}

	public int getWorkshopGroupId() {
		return workshopGroupId;
	}

	public void setWorkshopGroupId(int workshopGroupId) {
		this.workshopGroupId = workshopGroupId;
	}

	public String getProductDescription() {
		return productDescription;
	}

	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Double getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(Double productPrice) {
		this.productPrice = productPrice;
	}

	public String getOtherProductServiceDetails() {
		return otherProductServiceDetails;
	}

	public void setOtherProductServiceDetails(String otherProductServiceDetails) {
		this.otherProductServiceDetails = otherProductServiceDetails;
	}

	public RefServiceTypesEntity getRefServiceTypesEntity() {
		return refServiceTypesEntity;
	}

	public void setRefServiceTypesEntity(RefServiceTypesEntity refServiceTypesEntity) {
		this.refServiceTypesEntity = refServiceTypesEntity;
	}

	public DramaWorkshopGroupsEntity getDramaWorkshopGroupsEntity() {
		return dramaWorkshopGroupsEntity;
	}

	public void setDramaWorkshopGroupsEntity(DramaWorkshopGroupsEntity dramaWorkshopGroupsEntity) {
		this.dramaWorkshopGroupsEntity = dramaWorkshopGroupsEntity;
	}

	public ArrayList<BookingsEntity> getBookingsList() {
		return bookingsList;
	}

	public void setBookingsList(ArrayList<BookingsEntity> bookingsList) {
		this.bookingsList = bookingsList;
	}

	@Override
	public String toString() {
		return "ServicesEntity{" +
			(serviceId != 0 ? "serviceId=" + serviceId + "," : "") +
			(serviceTypeCode != null ? " serviceTypeCode=" + serviceTypeCode + "," : "") +
			(workshopGroupId != 0 ? "workshopGroupId=" + workshopGroupId + "," : "") +
			(productDescription != null ? " productDescription=" + productDescription + "," : "") +
			(productName != null ? " productName=" + productName + "," : "") +
			(productPrice != null ? " productPrice=" + productPrice + "," : "") +
			(otherProductServiceDetails != null ? " otherProductServiceDetails=" + otherProductServiceDetails + "," : "") +
			(refServiceTypesEntity != null ? " refServiceTypesEntity=" + refServiceTypesEntity + "," : "") +
			(dramaWorkshopGroupsEntity != null ? " dramaWorkshopGroupsEntity=" + dramaWorkshopGroupsEntity + "," : "") +
			(bookingsList != null ? " bookingsList=" + bookingsList + "," : "") +
			"}";
	}

}