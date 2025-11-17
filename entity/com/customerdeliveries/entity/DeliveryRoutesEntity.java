package com.customerdeliveries.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DeliveryRoutesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int routeId;

	private String routeName;

	private String otherRouteDetails;

	private ArrayList<DeliveryRouteLocationsEntity> deliveryRouteLocationsList;

	public int getRouteId() {
		return routeId;
	}

	public void setRouteId(int routeId) {
		this.routeId = routeId;
	}

	public String getRouteName() {
		return routeName;
	}

	public void setRouteName(String routeName) {
		this.routeName = routeName;
	}

	public String getOtherRouteDetails() {
		return otherRouteDetails;
	}

	public void setOtherRouteDetails(String otherRouteDetails) {
		this.otherRouteDetails = otherRouteDetails;
	}

	public ArrayList<DeliveryRouteLocationsEntity> getDeliveryRouteLocationsList() {
		return deliveryRouteLocationsList;
	}

	public void setDeliveryRouteLocationsList(ArrayList<DeliveryRouteLocationsEntity> deliveryRouteLocationsList) {
		this.deliveryRouteLocationsList = deliveryRouteLocationsList;
	}

	@Override
	public String toString() {
		return "DeliveryRoutesEntity{" +
			(routeId != 0 ? "routeId=" + routeId + "," : "") +
			(routeName != null ? " routeName=" + routeName + "," : "") +
			(otherRouteDetails != null ? " otherRouteDetails=" + otherRouteDetails + "," : "") +
			(deliveryRouteLocationsList != null ? " deliveryRouteLocationsList=" + deliveryRouteLocationsList + "," : "") +
			"}";
	}

}