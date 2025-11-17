package com.customerdeliveries.entity;

import java.io.Serializable;

public class OrderDeliveriesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String locationCode;

	private int actualOrderId;

	private String deliveryStatusCode;

	private int driverEmployeeId;

	private int truckId;

	private String deliveryDate;

	private EmployeesEntity employeesEntity;

	private DeliveryRouteLocationsEntity deliveryRouteLocationsEntity;

	private ActualOrdersEntity actualOrdersEntity;

	private TrucksEntity trucksEntity;

	public String getLocationCode() {
		return locationCode;
	}

	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}

	public int getActualOrderId() {
		return actualOrderId;
	}

	public void setActualOrderId(int actualOrderId) {
		this.actualOrderId = actualOrderId;
	}

	public String getDeliveryStatusCode() {
		return deliveryStatusCode;
	}

	public void setDeliveryStatusCode(String deliveryStatusCode) {
		this.deliveryStatusCode = deliveryStatusCode;
	}

	public int getDriverEmployeeId() {
		return driverEmployeeId;
	}

	public void setDriverEmployeeId(int driverEmployeeId) {
		this.driverEmployeeId = driverEmployeeId;
	}

	public int getTruckId() {
		return truckId;
	}

	public void setTruckId(int truckId) {
		this.truckId = truckId;
	}

	public String getDeliveryDate() {
		return deliveryDate;
	}

	public void setDeliveryDate(String deliveryDate) {
		this.deliveryDate = deliveryDate;
	}

	public EmployeesEntity getEmployeesEntity() {
		return employeesEntity;
	}

	public void setEmployeesEntity(EmployeesEntity employeesEntity) {
		this.employeesEntity = employeesEntity;
	}

	public DeliveryRouteLocationsEntity getDeliveryRouteLocationsEntity() {
		return deliveryRouteLocationsEntity;
	}

	public void setDeliveryRouteLocationsEntity(DeliveryRouteLocationsEntity deliveryRouteLocationsEntity) {
		this.deliveryRouteLocationsEntity = deliveryRouteLocationsEntity;
	}

	public ActualOrdersEntity getActualOrdersEntity() {
		return actualOrdersEntity;
	}

	public void setActualOrdersEntity(ActualOrdersEntity actualOrdersEntity) {
		this.actualOrdersEntity = actualOrdersEntity;
	}

	public TrucksEntity getTrucksEntity() {
		return trucksEntity;
	}

	public void setTrucksEntity(TrucksEntity trucksEntity) {
		this.trucksEntity = trucksEntity;
	}

	@Override
	public String toString() {
		return "OrderDeliveriesEntity{" +
			(locationCode != null ? " locationCode=" + locationCode + "," : "") +
			(actualOrderId != 0 ? "actualOrderId=" + actualOrderId + "," : "") +
			(deliveryStatusCode != null ? " deliveryStatusCode=" + deliveryStatusCode + "," : "") +
			(driverEmployeeId != 0 ? "driverEmployeeId=" + driverEmployeeId + "," : "") +
			(truckId != 0 ? "truckId=" + truckId + "," : "") +
			(deliveryDate != null ? " deliveryDate=" + deliveryDate + "," : "") +
			(employeesEntity != null ? " employeesEntity=" + employeesEntity + "," : "") +
			(deliveryRouteLocationsEntity != null ? " deliveryRouteLocationsEntity=" + deliveryRouteLocationsEntity + "," : "") +
			(actualOrdersEntity != null ? " actualOrdersEntity=" + actualOrdersEntity + "," : "") +
			(trucksEntity != null ? " trucksEntity=" + trucksEntity + "," : "") +
			"}";
	}

}