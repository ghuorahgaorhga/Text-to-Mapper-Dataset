package com.phone1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ChipModelEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String modelName;

	private Double launchYear;

	private Double rAMMib;

	private Double rOMMib;

	private String slots;

	private String wiFi;

	private String bluetooth;

	private ArrayList<PhoneEntity> phoneList;

	public String getModelName() {
		return modelName;
	}

	public void setModelName(String modelName) {
		this.modelName = modelName;
	}

	public Double getLaunchYear() {
		return launchYear;
	}

	public void setLaunchYear(Double launchYear) {
		this.launchYear = launchYear;
	}

	public Double getRAMMib() {
		return rAMMib;
	}

	public void setRAMMib(Double rAMMib) {
		this.rAMMib = rAMMib;
	}

	public Double getROMMib() {
		return rOMMib;
	}

	public void setROMMib(Double rOMMib) {
		this.rOMMib = rOMMib;
	}

	public String getSlots() {
		return slots;
	}

	public void setSlots(String slots) {
		this.slots = slots;
	}

	public String getWiFi() {
		return wiFi;
	}

	public void setWiFi(String wiFi) {
		this.wiFi = wiFi;
	}

	public String getBluetooth() {
		return bluetooth;
	}

	public void setBluetooth(String bluetooth) {
		this.bluetooth = bluetooth;
	}

	public ArrayList<PhoneEntity> getPhoneList() {
		return phoneList;
	}

	public void setPhoneList(ArrayList<PhoneEntity> phoneList) {
		this.phoneList = phoneList;
	}

	@Override
	public String toString() {
		return "ChipModelEntity{" +
			(modelName != null ? " modelName=" + modelName + "," : "") +
			(launchYear != null ? " launchYear=" + launchYear + "," : "") +
			(rAMMib != null ? " rAMMib=" + rAMMib + "," : "") +
			(rOMMib != null ? " rOMMib=" + rOMMib + "," : "") +
			(slots != null ? " slots=" + slots + "," : "") +
			(wiFi != null ? " wiFi=" + wiFi + "," : "") +
			(bluetooth != null ? " bluetooth=" + bluetooth + "," : "") +
			(phoneList != null ? " phoneList=" + phoneList + "," : "") +
			"}";
	}

}