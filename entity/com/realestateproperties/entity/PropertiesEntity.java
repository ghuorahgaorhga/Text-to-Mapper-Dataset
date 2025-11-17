package com.realestateproperties.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PropertiesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int propertyId;

	private String propertyTypeCode;

	private String dateOnMarket;

	private String dateSold;

	private String propertyName;

	private String propertyAddress;

	private int roomCount;

	private Double vendorRequestedPrice;

	private Double buyerOfferedPrice;

	private Double agreedSellingPrice;

	private String aptFeature1;

	private String aptFeature2;

	private String aptFeature3;

	private String fldFeature1;

	private String fldFeature2;

	private String fldFeature3;

	private String hseFeature1;

	private String hseFeature2;

	private String hseFeature3;

	private String othFeature1;

	private String othFeature2;

	private String othFeature3;

	private String shpFeature1;

	private String shpFeature2;

	private String shpFeature3;

	private String otherPropertyDetails;

	private RefPropertyTypesEntity refPropertyTypesEntity;

	private ArrayList<OtherPropertyFeaturesEntity> otherPropertyFeaturesList;

	public int getPropertyId() {
		return propertyId;
	}

	public void setPropertyId(int propertyId) {
		this.propertyId = propertyId;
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

	public String getDateSold() {
		return dateSold;
	}

	public void setDateSold(String dateSold) {
		this.dateSold = dateSold;
	}

	public String getPropertyName() {
		return propertyName;
	}

	public void setPropertyName(String propertyName) {
		this.propertyName = propertyName;
	}

	public String getPropertyAddress() {
		return propertyAddress;
	}

	public void setPropertyAddress(String propertyAddress) {
		this.propertyAddress = propertyAddress;
	}

	public int getRoomCount() {
		return roomCount;
	}

	public void setRoomCount(int roomCount) {
		this.roomCount = roomCount;
	}

	public Double getVendorRequestedPrice() {
		return vendorRequestedPrice;
	}

	public void setVendorRequestedPrice(Double vendorRequestedPrice) {
		this.vendorRequestedPrice = vendorRequestedPrice;
	}

	public Double getBuyerOfferedPrice() {
		return buyerOfferedPrice;
	}

	public void setBuyerOfferedPrice(Double buyerOfferedPrice) {
		this.buyerOfferedPrice = buyerOfferedPrice;
	}

	public Double getAgreedSellingPrice() {
		return agreedSellingPrice;
	}

	public void setAgreedSellingPrice(Double agreedSellingPrice) {
		this.agreedSellingPrice = agreedSellingPrice;
	}

	public String getAptFeature1() {
		return aptFeature1;
	}

	public void setAptFeature1(String aptFeature1) {
		this.aptFeature1 = aptFeature1;
	}

	public String getAptFeature2() {
		return aptFeature2;
	}

	public void setAptFeature2(String aptFeature2) {
		this.aptFeature2 = aptFeature2;
	}

	public String getAptFeature3() {
		return aptFeature3;
	}

	public void setAptFeature3(String aptFeature3) {
		this.aptFeature3 = aptFeature3;
	}

	public String getFldFeature1() {
		return fldFeature1;
	}

	public void setFldFeature1(String fldFeature1) {
		this.fldFeature1 = fldFeature1;
	}

	public String getFldFeature2() {
		return fldFeature2;
	}

	public void setFldFeature2(String fldFeature2) {
		this.fldFeature2 = fldFeature2;
	}

	public String getFldFeature3() {
		return fldFeature3;
	}

	public void setFldFeature3(String fldFeature3) {
		this.fldFeature3 = fldFeature3;
	}

	public String getHseFeature1() {
		return hseFeature1;
	}

	public void setHseFeature1(String hseFeature1) {
		this.hseFeature1 = hseFeature1;
	}

	public String getHseFeature2() {
		return hseFeature2;
	}

	public void setHseFeature2(String hseFeature2) {
		this.hseFeature2 = hseFeature2;
	}

	public String getHseFeature3() {
		return hseFeature3;
	}

	public void setHseFeature3(String hseFeature3) {
		this.hseFeature3 = hseFeature3;
	}

	public String getOthFeature1() {
		return othFeature1;
	}

	public void setOthFeature1(String othFeature1) {
		this.othFeature1 = othFeature1;
	}

	public String getOthFeature2() {
		return othFeature2;
	}

	public void setOthFeature2(String othFeature2) {
		this.othFeature2 = othFeature2;
	}

	public String getOthFeature3() {
		return othFeature3;
	}

	public void setOthFeature3(String othFeature3) {
		this.othFeature3 = othFeature3;
	}

	public String getShpFeature1() {
		return shpFeature1;
	}

	public void setShpFeature1(String shpFeature1) {
		this.shpFeature1 = shpFeature1;
	}

	public String getShpFeature2() {
		return shpFeature2;
	}

	public void setShpFeature2(String shpFeature2) {
		this.shpFeature2 = shpFeature2;
	}

	public String getShpFeature3() {
		return shpFeature3;
	}

	public void setShpFeature3(String shpFeature3) {
		this.shpFeature3 = shpFeature3;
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

	public ArrayList<OtherPropertyFeaturesEntity> getOtherPropertyFeaturesList() {
		return otherPropertyFeaturesList;
	}

	public void setOtherPropertyFeaturesList(ArrayList<OtherPropertyFeaturesEntity> otherPropertyFeaturesList) {
		this.otherPropertyFeaturesList = otherPropertyFeaturesList;
	}

	@Override
	public String toString() {
		return "PropertiesEntity{" +
			(propertyId != 0 ? "propertyId=" + propertyId + "," : "") +
			(propertyTypeCode != null ? " propertyTypeCode=" + propertyTypeCode + "," : "") +
			(dateOnMarket != null ? " dateOnMarket=" + dateOnMarket + "," : "") +
			(dateSold != null ? " dateSold=" + dateSold + "," : "") +
			(propertyName != null ? " propertyName=" + propertyName + "," : "") +
			(propertyAddress != null ? " propertyAddress=" + propertyAddress + "," : "") +
			(roomCount != 0 ? "roomCount=" + roomCount + "," : "") +
			(vendorRequestedPrice != null ? " vendorRequestedPrice=" + vendorRequestedPrice + "," : "") +
			(buyerOfferedPrice != null ? " buyerOfferedPrice=" + buyerOfferedPrice + "," : "") +
			(agreedSellingPrice != null ? " agreedSellingPrice=" + agreedSellingPrice + "," : "") +
			(aptFeature1 != null ? " aptFeature1=" + aptFeature1 + "," : "") +
			(aptFeature2 != null ? " aptFeature2=" + aptFeature2 + "," : "") +
			(aptFeature3 != null ? " aptFeature3=" + aptFeature3 + "," : "") +
			(fldFeature1 != null ? " fldFeature1=" + fldFeature1 + "," : "") +
			(fldFeature2 != null ? " fldFeature2=" + fldFeature2 + "," : "") +
			(fldFeature3 != null ? " fldFeature3=" + fldFeature3 + "," : "") +
			(hseFeature1 != null ? " hseFeature1=" + hseFeature1 + "," : "") +
			(hseFeature2 != null ? " hseFeature2=" + hseFeature2 + "," : "") +
			(hseFeature3 != null ? " hseFeature3=" + hseFeature3 + "," : "") +
			(othFeature1 != null ? " othFeature1=" + othFeature1 + "," : "") +
			(othFeature2 != null ? " othFeature2=" + othFeature2 + "," : "") +
			(othFeature3 != null ? " othFeature3=" + othFeature3 + "," : "") +
			(shpFeature1 != null ? " shpFeature1=" + shpFeature1 + "," : "") +
			(shpFeature2 != null ? " shpFeature2=" + shpFeature2 + "," : "") +
			(shpFeature3 != null ? " shpFeature3=" + shpFeature3 + "," : "") +
			(otherPropertyDetails != null ? " otherPropertyDetails=" + otherPropertyDetails + "," : "") +
			(refPropertyTypesEntity != null ? " refPropertyTypesEntity=" + refPropertyTypesEntity + "," : "") +
			(otherPropertyFeaturesList != null ? " otherPropertyFeaturesList=" + otherPropertyFeaturesList + "," : "") +
			"}";
	}

}