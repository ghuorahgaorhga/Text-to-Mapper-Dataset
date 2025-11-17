package com.solvencyii.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class EventsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int eventId;

	private int addressId;

	private int channelId;

	private String eventTypeCode;

	private int financeId;

	private int locationId;

	private FinancesEntity financesEntity;

	private AddressesEntity addressesEntity;

	private LocationsEntity locationsEntity;

	private ArrayList<ProductsInEventsEntity> productsInEventsList;

	private ArrayList<PartiesInEventsEntity> partiesInEventsList;

	private ArrayList<AgreementsEntity> agreementsList;

	private ArrayList<AssetsInEventsEntity> assetsInEventsList;

	public int getEventId() {
		return eventId;
	}

	public void setEventId(int eventId) {
		this.eventId = eventId;
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public int getChannelId() {
		return channelId;
	}

	public void setChannelId(int channelId) {
		this.channelId = channelId;
	}

	public String getEventTypeCode() {
		return eventTypeCode;
	}

	public void setEventTypeCode(String eventTypeCode) {
		this.eventTypeCode = eventTypeCode;
	}

	public int getFinanceId() {
		return financeId;
	}

	public void setFinanceId(int financeId) {
		this.financeId = financeId;
	}

	public int getLocationId() {
		return locationId;
	}

	public void setLocationId(int locationId) {
		this.locationId = locationId;
	}

	public FinancesEntity getFinancesEntity() {
		return financesEntity;
	}

	public void setFinancesEntity(FinancesEntity financesEntity) {
		this.financesEntity = financesEntity;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	public LocationsEntity getLocationsEntity() {
		return locationsEntity;
	}

	public void setLocationsEntity(LocationsEntity locationsEntity) {
		this.locationsEntity = locationsEntity;
	}

	public ArrayList<ProductsInEventsEntity> getProductsInEventsList() {
		return productsInEventsList;
	}

	public void setProductsInEventsList(ArrayList<ProductsInEventsEntity> productsInEventsList) {
		this.productsInEventsList = productsInEventsList;
	}

	public ArrayList<PartiesInEventsEntity> getPartiesInEventsList() {
		return partiesInEventsList;
	}

	public void setPartiesInEventsList(ArrayList<PartiesInEventsEntity> partiesInEventsList) {
		this.partiesInEventsList = partiesInEventsList;
	}

	public ArrayList<AgreementsEntity> getAgreementsList() {
		return agreementsList;
	}

	public void setAgreementsList(ArrayList<AgreementsEntity> agreementsList) {
		this.agreementsList = agreementsList;
	}

	public ArrayList<AssetsInEventsEntity> getAssetsInEventsList() {
		return assetsInEventsList;
	}

	public void setAssetsInEventsList(ArrayList<AssetsInEventsEntity> assetsInEventsList) {
		this.assetsInEventsList = assetsInEventsList;
	}

	@Override
	public String toString() {
		return "EventsEntity{" +
			(eventId != 0 ? "eventId=" + eventId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(channelId != 0 ? "channelId=" + channelId + "," : "") +
			(eventTypeCode != null ? " eventTypeCode=" + eventTypeCode + "," : "") +
			(financeId != 0 ? "financeId=" + financeId + "," : "") +
			(locationId != 0 ? "locationId=" + locationId + "," : "") +
			(financesEntity != null ? " financesEntity=" + financesEntity + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(locationsEntity != null ? " locationsEntity=" + locationsEntity + "," : "") +
			(productsInEventsList != null ? " productsInEventsList=" + productsInEventsList + "," : "") +
			(partiesInEventsList != null ? " partiesInEventsList=" + partiesInEventsList + "," : "") +
			(agreementsList != null ? " agreementsList=" + agreementsList + "," : "") +
			(assetsInEventsList != null ? " assetsInEventsList=" + assetsInEventsList + "," : "") +
			"}";
	}

}