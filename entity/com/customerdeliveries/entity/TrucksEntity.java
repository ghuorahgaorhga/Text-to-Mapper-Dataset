package com.customerdeliveries.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TrucksEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int truckId;

	private String truckLicenceNumber;

	private String truckDetails;

	private ArrayList<OrderDeliveriesEntity> orderDeliveriesList;

	public int getTruckId() {
		return truckId;
	}

	public void setTruckId(int truckId) {
		this.truckId = truckId;
	}

	public String getTruckLicenceNumber() {
		return truckLicenceNumber;
	}

	public void setTruckLicenceNumber(String truckLicenceNumber) {
		this.truckLicenceNumber = truckLicenceNumber;
	}

	public String getTruckDetails() {
		return truckDetails;
	}

	public void setTruckDetails(String truckDetails) {
		this.truckDetails = truckDetails;
	}

	public ArrayList<OrderDeliveriesEntity> getOrderDeliveriesList() {
		return orderDeliveriesList;
	}

	public void setOrderDeliveriesList(ArrayList<OrderDeliveriesEntity> orderDeliveriesList) {
		this.orderDeliveriesList = orderDeliveriesList;
	}

	@Override
	public String toString() {
		return "TrucksEntity{" +
			(truckId != 0 ? "truckId=" + truckId + "," : "") +
			(truckLicenceNumber != null ? " truckLicenceNumber=" + truckLicenceNumber + "," : "") +
			(truckDetails != null ? " truckDetails=" + truckDetails + "," : "") +
			(orderDeliveriesList != null ? " orderDeliveriesList=" + orderDeliveriesList + "," : "") +
			"}";
	}

}