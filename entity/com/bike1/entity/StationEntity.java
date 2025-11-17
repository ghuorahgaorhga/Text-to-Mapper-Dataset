package com.bike1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private Double lat;

	private Double lng;

	private int dockCount;

	private String city;

	private String installationDate;

	private ArrayList<StatusEntity> statusList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getLat() {
		return lat;
	}

	public void setLat(Double lat) {
		this.lat = lat;
	}

	public Double getLng() {
		return lng;
	}

	public void setLng(Double lng) {
		this.lng = lng;
	}

	public int getDockCount() {
		return dockCount;
	}

	public void setDockCount(int dockCount) {
		this.dockCount = dockCount;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getInstallationDate() {
		return installationDate;
	}

	public void setInstallationDate(String installationDate) {
		this.installationDate = installationDate;
	}

	public ArrayList<StatusEntity> getStatusList() {
		return statusList;
	}

	public void setStatusList(ArrayList<StatusEntity> statusList) {
		this.statusList = statusList;
	}

	@Override
	public String toString() {
		return "StationEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(lat != null ? " lat=" + lat + "," : "") +
			(lng != null ? " lng=" + lng + "," : "") +
			(dockCount != 0 ? "dockCount=" + dockCount + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(installationDate != null ? " installationDate=" + installationDate + "," : "") +
			(statusList != null ? " statusList=" + statusList + "," : "") +
			"}";
	}

}