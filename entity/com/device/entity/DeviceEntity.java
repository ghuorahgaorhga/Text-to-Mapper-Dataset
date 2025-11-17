package com.device.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DeviceEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int deviceId;

	private String device;

	private String carrier;

	private String packageVersion;

	private String applications;

	private String softwarePlatform;

	private ArrayList<StockEntity> stockList;

	public int getDeviceId() {
		return deviceId;
	}

	public void setDeviceId(int deviceId) {
		this.deviceId = deviceId;
	}

	public String getDevice() {
		return device;
	}

	public void setDevice(String device) {
		this.device = device;
	}

	public String getCarrier() {
		return carrier;
	}

	public void setCarrier(String carrier) {
		this.carrier = carrier;
	}

	public String getPackageVersion() {
		return packageVersion;
	}

	public void setPackageVersion(String packageVersion) {
		this.packageVersion = packageVersion;
	}

	public String getApplications() {
		return applications;
	}

	public void setApplications(String applications) {
		this.applications = applications;
	}

	public String getSoftwarePlatform() {
		return softwarePlatform;
	}

	public void setSoftwarePlatform(String softwarePlatform) {
		this.softwarePlatform = softwarePlatform;
	}

	public ArrayList<StockEntity> getStockList() {
		return stockList;
	}

	public void setStockList(ArrayList<StockEntity> stockList) {
		this.stockList = stockList;
	}

	@Override
	public String toString() {
		return "DeviceEntity{" +
			(deviceId != 0 ? "deviceId=" + deviceId + "," : "") +
			(device != null ? " device=" + device + "," : "") +
			(carrier != null ? " carrier=" + carrier + "," : "") +
			(packageVersion != null ? " packageVersion=" + packageVersion + "," : "") +
			(applications != null ? " applications=" + applications + "," : "") +
			(softwarePlatform != null ? " softwarePlatform=" + softwarePlatform + "," : "") +
			(stockList != null ? " stockList=" + stockList + "," : "") +
			"}";
	}

}