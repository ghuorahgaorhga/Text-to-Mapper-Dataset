package com.gascompany.entity;

import java.io.Serializable;

public class GasStationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stationId;

	private int openYear;

	private String location;

	private String managerName;

	private String viceManagerName;

	private String representativeName;

	private StationCompanyEntity stationCompanyEntity;

	public int getStationId() {
		return stationId;
	}

	public void setStationId(int stationId) {
		this.stationId = stationId;
	}

	public int getOpenYear() {
		return openYear;
	}

	public void setOpenYear(int openYear) {
		this.openYear = openYear;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getManagerName() {
		return managerName;
	}

	public void setManagerName(String managerName) {
		this.managerName = managerName;
	}

	public String getViceManagerName() {
		return viceManagerName;
	}

	public void setViceManagerName(String viceManagerName) {
		this.viceManagerName = viceManagerName;
	}

	public String getRepresentativeName() {
		return representativeName;
	}

	public void setRepresentativeName(String representativeName) {
		this.representativeName = representativeName;
	}

	public StationCompanyEntity getStationCompanyEntity() {
		return stationCompanyEntity;
	}

	public void setStationCompanyEntity(StationCompanyEntity stationCompanyEntity) {
		this.stationCompanyEntity = stationCompanyEntity;
	}

	@Override
	public String toString() {
		return "GasStationEntity{" +
			(stationId != 0 ? "stationId=" + stationId + "," : "") +
			(openYear != 0 ? "openYear=" + openYear + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(managerName != null ? " managerName=" + managerName + "," : "") +
			(viceManagerName != null ? " viceManagerName=" + viceManagerName + "," : "") +
			(representativeName != null ? " representativeName=" + representativeName + "," : "") +
			(stationCompanyEntity != null ? " stationCompanyEntity=" + stationCompanyEntity + "," : "") +
			"}";
	}

}