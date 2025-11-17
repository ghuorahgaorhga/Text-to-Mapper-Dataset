package com.vehiclerent.entity;

import java.io.Serializable;

public class RentingHistoryEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private int customerId;

	private int discountId;

	private int vehiclesId;

	private int totalHours;

	private DiscountEntity discountEntity;

	private VehiclesEntity vehiclesEntity;

	private CustomersEntity customersEntity;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getDiscountId() {
		return discountId;
	}

	public void setDiscountId(int discountId) {
		this.discountId = discountId;
	}

	public int getVehiclesId() {
		return vehiclesId;
	}

	public void setVehiclesId(int vehiclesId) {
		this.vehiclesId = vehiclesId;
	}

	public int getTotalHours() {
		return totalHours;
	}

	public void setTotalHours(int totalHours) {
		this.totalHours = totalHours;
	}

	public DiscountEntity getDiscountEntity() {
		return discountEntity;
	}

	public void setDiscountEntity(DiscountEntity discountEntity) {
		this.discountEntity = discountEntity;
	}

	public VehiclesEntity getVehiclesEntity() {
		return vehiclesEntity;
	}

	public void setVehiclesEntity(VehiclesEntity vehiclesEntity) {
		this.vehiclesEntity = vehiclesEntity;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	@Override
	public String toString() {
		return "RentingHistoryEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(discountId != 0 ? "discountId=" + discountId + "," : "") +
			(vehiclesId != 0 ? "vehiclesId=" + vehiclesId + "," : "") +
			(totalHours != 0 ? "totalHours=" + totalHours + "," : "") +
			(discountEntity != null ? " discountEntity=" + discountEntity + "," : "") +
			(vehiclesEntity != null ? " vehiclesEntity=" + vehiclesEntity + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			"}";
	}

}