package com.crethemepark.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TouristAttractionsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int touristAttractionId;

	private String attractionTypeCode;

	private int locationId;

	private String howToGetThere;

	private String name;

	private String description;

	private String openingHours;

	private String otherDetails;

	private RefAttractionTypesEntity refAttractionTypesEntity;

	private LocationsEntity locationsEntity;

	private StreetMarketsEntity streetMarketsEntity;

	private ShopsEntity shopsEntity;

	private MuseumsEntity museumsEntity;

	private RoyalFamilyEntity royalFamilyEntity;

	private ThemeParksEntity themeParksEntity;

	private ArrayList<VisitsEntity> visitsList;

	private ArrayList<PhotosEntity> photosList;

	private ArrayList<StaffEntity> staffList;

	private ArrayList<FeaturesEntity> featuresList;

	public int getTouristAttractionId() {
		return touristAttractionId;
	}

	public void setTouristAttractionId(int touristAttractionId) {
		this.touristAttractionId = touristAttractionId;
	}

	public String getAttractionTypeCode() {
		return attractionTypeCode;
	}

	public void setAttractionTypeCode(String attractionTypeCode) {
		this.attractionTypeCode = attractionTypeCode;
	}

	public int getLocationId() {
		return locationId;
	}

	public void setLocationId(int locationId) {
		this.locationId = locationId;
	}

	public String getHowToGetThere() {
		return howToGetThere;
	}

	public void setHowToGetThere(String howToGetThere) {
		this.howToGetThere = howToGetThere;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getOpeningHours() {
		return openingHours;
	}

	public void setOpeningHours(String openingHours) {
		this.openingHours = openingHours;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public RefAttractionTypesEntity getRefAttractionTypesEntity() {
		return refAttractionTypesEntity;
	}

	public void setRefAttractionTypesEntity(RefAttractionTypesEntity refAttractionTypesEntity) {
		this.refAttractionTypesEntity = refAttractionTypesEntity;
	}

	public LocationsEntity getLocationsEntity() {
		return locationsEntity;
	}

	public void setLocationsEntity(LocationsEntity locationsEntity) {
		this.locationsEntity = locationsEntity;
	}

	public StreetMarketsEntity getStreetMarketsEntity() {
		return streetMarketsEntity;
	}

	public void setStreetMarketsEntity(StreetMarketsEntity streetMarketsEntity) {
		this.streetMarketsEntity = streetMarketsEntity;
	}

	public ShopsEntity getShopsEntity() {
		return shopsEntity;
	}

	public void setShopsEntity(ShopsEntity shopsEntity) {
		this.shopsEntity = shopsEntity;
	}

	public MuseumsEntity getMuseumsEntity() {
		return museumsEntity;
	}

	public void setMuseumsEntity(MuseumsEntity museumsEntity) {
		this.museumsEntity = museumsEntity;
	}

	public RoyalFamilyEntity getRoyalFamilyEntity() {
		return royalFamilyEntity;
	}

	public void setRoyalFamilyEntity(RoyalFamilyEntity royalFamilyEntity) {
		this.royalFamilyEntity = royalFamilyEntity;
	}

	public ThemeParksEntity getThemeParksEntity() {
		return themeParksEntity;
	}

	public void setThemeParksEntity(ThemeParksEntity themeParksEntity) {
		this.themeParksEntity = themeParksEntity;
	}

	public ArrayList<VisitsEntity> getVisitsList() {
		return visitsList;
	}

	public void setVisitsList(ArrayList<VisitsEntity> visitsList) {
		this.visitsList = visitsList;
	}

	public ArrayList<PhotosEntity> getPhotosList() {
		return photosList;
	}

	public void setPhotosList(ArrayList<PhotosEntity> photosList) {
		this.photosList = photosList;
	}

	public ArrayList<StaffEntity> getStaffList() {
		return staffList;
	}

	public void setStaffList(ArrayList<StaffEntity> staffList) {
		this.staffList = staffList;
	}

	public ArrayList<FeaturesEntity> getFeaturesList() {
		return featuresList;
	}

	public void setFeaturesList(ArrayList<FeaturesEntity> featuresList) {
		this.featuresList = featuresList;
	}

	@Override
	public String toString() {
		return "TouristAttractionsEntity{" +
			(touristAttractionId != 0 ? "touristAttractionId=" + touristAttractionId + "," : "") +
			(attractionTypeCode != null ? " attractionTypeCode=" + attractionTypeCode + "," : "") +
			(locationId != 0 ? "locationId=" + locationId + "," : "") +
			(howToGetThere != null ? " howToGetThere=" + howToGetThere + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(description != null ? " description=" + description + "," : "") +
			(openingHours != null ? " openingHours=" + openingHours + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(refAttractionTypesEntity != null ? " refAttractionTypesEntity=" + refAttractionTypesEntity + "," : "") +
			(locationsEntity != null ? " locationsEntity=" + locationsEntity + "," : "") +
			(streetMarketsEntity != null ? " streetMarketsEntity=" + streetMarketsEntity + "," : "") +
			(shopsEntity != null ? " shopsEntity=" + shopsEntity + "," : "") +
			(museumsEntity != null ? " museumsEntity=" + museumsEntity + "," : "") +
			(royalFamilyEntity != null ? " royalFamilyEntity=" + royalFamilyEntity + "," : "") +
			(themeParksEntity != null ? " themeParksEntity=" + themeParksEntity + "," : "") +
			(visitsList != null ? " visitsList=" + visitsList + "," : "") +
			(photosList != null ? " photosList=" + photosList + "," : "") +
			(staffList != null ? " staffList=" + staffList + "," : "") +
			(featuresList != null ? " featuresList=" + featuresList + "," : "") +
			"}";
	}

}