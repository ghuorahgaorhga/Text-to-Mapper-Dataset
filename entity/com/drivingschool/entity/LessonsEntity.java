package com.drivingschool.entity;

import java.io.Serializable;

public class LessonsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int lessonId;

	private int customerId;

	private String lessonStatusCode;

	private int staffId;

	private int vehicleId;

	private String lessonDate;

	private String lessonTime;

	private Double price;

	private CustomersEntity customersEntity;

	private StaffEntity staffEntity;

	private VehiclesEntity vehiclesEntity;

	public int getLessonId() {
		return lessonId;
	}

	public void setLessonId(int lessonId) {
		this.lessonId = lessonId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getLessonStatusCode() {
		return lessonStatusCode;
	}

	public void setLessonStatusCode(String lessonStatusCode) {
		this.lessonStatusCode = lessonStatusCode;
	}

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public int getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(int vehicleId) {
		this.vehicleId = vehicleId;
	}

	public String getLessonDate() {
		return lessonDate;
	}

	public void setLessonDate(String lessonDate) {
		this.lessonDate = lessonDate;
	}

	public String getLessonTime() {
		return lessonTime;
	}

	public void setLessonTime(String lessonTime) {
		this.lessonTime = lessonTime;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	public StaffEntity getStaffEntity() {
		return staffEntity;
	}

	public void setStaffEntity(StaffEntity staffEntity) {
		this.staffEntity = staffEntity;
	}

	public VehiclesEntity getVehiclesEntity() {
		return vehiclesEntity;
	}

	public void setVehiclesEntity(VehiclesEntity vehiclesEntity) {
		this.vehiclesEntity = vehiclesEntity;
	}

	@Override
	public String toString() {
		return "LessonsEntity{" +
			(lessonId != 0 ? "lessonId=" + lessonId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(lessonStatusCode != null ? " lessonStatusCode=" + lessonStatusCode + "," : "") +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			(vehicleId != 0 ? "vehicleId=" + vehicleId + "," : "") +
			(lessonDate != null ? " lessonDate=" + lessonDate + "," : "") +
			(lessonTime != null ? " lessonTime=" + lessonTime + "," : "") +
			(price != null ? " price=" + price + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(staffEntity != null ? " staffEntity=" + staffEntity + "," : "") +
			(vehiclesEntity != null ? " vehiclesEntity=" + vehiclesEntity + "," : "") +
			"}";
	}

}