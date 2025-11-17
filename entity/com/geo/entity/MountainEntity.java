package com.geo.entity;

import java.io.Serializable;

public class MountainEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String mountainName;

	private int mountainAltitude;

	private String countryName;

	private String stateName;

	private StateEntity stateEntity;

	public String getMountainName() {
		return mountainName;
	}

	public void setMountainName(String mountainName) {
		this.mountainName = mountainName;
	}

	public int getMountainAltitude() {
		return mountainAltitude;
	}

	public void setMountainAltitude(int mountainAltitude) {
		this.mountainAltitude = mountainAltitude;
	}

	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	public StateEntity getStateEntity() {
		return stateEntity;
	}

	public void setStateEntity(StateEntity stateEntity) {
		this.stateEntity = stateEntity;
	}

	@Override
	public String toString() {
		return "MountainEntity{" +
			(mountainName != null ? " mountainName=" + mountainName + "," : "") +
			(mountainAltitude != 0 ? "mountainAltitude=" + mountainAltitude + "," : "") +
			(countryName != null ? " countryName=" + countryName + "," : "") +
			(stateName != null ? " stateName=" + stateName + "," : "") +
			(stateEntity != null ? " stateEntity=" + stateEntity + "," : "") +
			"}";
	}

}