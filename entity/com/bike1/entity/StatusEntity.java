package com.bike1.entity;

import java.io.Serializable;

public class StatusEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stationId;

	private int bikesAvailable;

	private int docksAvailable;

	private String time;

	private StationEntity stationEntity;

	public int getStationId() {
		return stationId;
	}

	public void setStationId(int stationId) {
		this.stationId = stationId;
	}

	public int getBikesAvailable() {
		return bikesAvailable;
	}

	public void setBikesAvailable(int bikesAvailable) {
		this.bikesAvailable = bikesAvailable;
	}

	public int getDocksAvailable() {
		return docksAvailable;
	}

	public void setDocksAvailable(int docksAvailable) {
		this.docksAvailable = docksAvailable;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public StationEntity getStationEntity() {
		return stationEntity;
	}

	public void setStationEntity(StationEntity stationEntity) {
		this.stationEntity = stationEntity;
	}

	@Override
	public String toString() {
		return "StatusEntity{" +
			(stationId != 0 ? "stationId=" + stationId + "," : "") +
			(bikesAvailable != 0 ? "bikesAvailable=" + bikesAvailable + "," : "") +
			(docksAvailable != 0 ? "docksAvailable=" + docksAvailable + "," : "") +
			(time != null ? " time=" + time + "," : "") +
			(stationEntity != null ? " stationEntity=" + stationEntity + "," : "") +
			"}";
	}

}