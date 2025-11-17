package com.bike1.entity;

import java.io.Serializable;

public class TripEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private int duration;

	private String startDate;

	private String startStationName;

	private int startStationId;

	private String endDate;

	private String endStationName;

	private int endStationId;

	private int bikeId;

	private String subscriptionType;

	private int zipCode;

	private StationEntity startStationEntity;

	private StationEntity endStationEntity;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getStartStationName() {
		return startStationName;
	}

	public void setStartStationName(String startStationName) {
		this.startStationName = startStationName;
	}

	public int getStartStationId() {
		return startStationId;
	}

	public void setStartStationId(int startStationId) {
		this.startStationId = startStationId;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getEndStationName() {
		return endStationName;
	}

	public void setEndStationName(String endStationName) {
		this.endStationName = endStationName;
	}

	public int getEndStationId() {
		return endStationId;
	}

	public void setEndStationId(int endStationId) {
		this.endStationId = endStationId;
	}

	public int getBikeId() {
		return bikeId;
	}

	public void setBikeId(int bikeId) {
		this.bikeId = bikeId;
	}

	public String getSubscriptionType() {
		return subscriptionType;
	}

	public void setSubscriptionType(String subscriptionType) {
		this.subscriptionType = subscriptionType;
	}

	public int getZipCode() {
		return zipCode;
	}

	public void setZipCode(int zipCode) {
		this.zipCode = zipCode;
	}

	public StationEntity getEndStationEntity() {
		return endStationEntity;
	}

	public void setEndStationEntity(StationEntity endStationEntity) {
		this.endStationEntity = endStationEntity;
	}

	public StationEntity getStartStationEntity() {
		return startStationEntity;
	}

	public void setStartStationEntity(StationEntity startStationEntity) {
		this.startStationEntity = startStationEntity;
	}

	@Override
	public String toString() {
		return "TripEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(duration != 0 ? "duration=" + duration + "," : "") +
			(startDate != null ? " startDate=" + startDate + "," : "") +
			(startStationName != null ? " startStationName=" + startStationName + "," : "") +
			(startStationId != 0 ? "startStationId=" + startStationId + "," : "") +
			(endDate != null ? " endDate=" + endDate + "," : "") +
			(endStationName != null ? " endStationName=" + endStationName + "," : "") +
			(endStationId != 0 ? "endStationId=" + endStationId + "," : "") +
			(bikeId != 0 ? "bikeId=" + bikeId + "," : "") +
			(subscriptionType != null ? " subscriptionType=" + subscriptionType + "," : "") +
			(zipCode != 0 ? "zipCode=" + zipCode + "," : "") +
			(endStationEntity != null ? " endStationEntity=" + endStationEntity + "," : "") +
			(startStationEntity != null ? " startStationEntity=" + startStationEntity : "") +
			"}";
	}

}