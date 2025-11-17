package com.customerdeliveries.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DeliveryRouteLocationsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String locationCode;

	private int routeId;

	private int locationAddressId;

	private String locationName;

	private DeliveryRoutesEntity deliveryRoutesEntity;

	private AddressesEntity addressesEntity;

	private ArrayList<OrderDeliveriesEntity> orderDeliveriesList;

	public String getLocationCode() {
		return locationCode;
	}

	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}

	public int getRouteId() {
		return routeId;
	}

	public void setRouteId(int routeId) {
		this.routeId = routeId;
	}

	public int getLocationAddressId() {
		return locationAddressId;
	}

	public void setLocationAddressId(int locationAddressId) {
		this.locationAddressId = locationAddressId;
	}

	public String getLocationName() {
		return locationName;
	}

	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}

	public DeliveryRoutesEntity getDeliveryRoutesEntity() {
		return deliveryRoutesEntity;
	}

	public void setDeliveryRoutesEntity(DeliveryRoutesEntity deliveryRoutesEntity) {
		this.deliveryRoutesEntity = deliveryRoutesEntity;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	public ArrayList<OrderDeliveriesEntity> getOrderDeliveriesList() {
		return orderDeliveriesList;
	}

	public void setOrderDeliveriesList(ArrayList<OrderDeliveriesEntity> orderDeliveriesList) {
		this.orderDeliveriesList = orderDeliveriesList;
	}

	@Override
	public String toString() {
		return "DeliveryRouteLocationsEntity{" +
			(locationCode != null ? " locationCode=" + locationCode + "," : "") +
			(routeId != 0 ? "routeId=" + routeId + "," : "") +
			(locationAddressId != 0 ? "locationAddressId=" + locationAddressId + "," : "") +
			(locationName != null ? " locationName=" + locationName + "," : "") +
			(deliveryRoutesEntity != null ? " deliveryRoutesEntity=" + deliveryRoutesEntity + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(orderDeliveriesList != null ? " orderDeliveriesList=" + orderDeliveriesList + "," : "") +
			"}";
	}

}