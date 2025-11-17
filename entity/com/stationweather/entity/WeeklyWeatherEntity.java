package com.stationweather.entity;

import java.io.Serializable;

public class WeeklyWeatherEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stationId;

	private String dayOfWeek;

	private int highTemperature;

	private int lowTemperature;

	private Double precipitation;

	private int windSpeedMph;

	private StationEntity stationEntity;

	public int getStationId() {
		return stationId;
	}

	public void setStationId(int stationId) {
		this.stationId = stationId;
	}

	public String getDayOfWeek() {
		return dayOfWeek;
	}

	public void setDayOfWeek(String dayOfWeek) {
		this.dayOfWeek = dayOfWeek;
	}

	public int getHighTemperature() {
		return highTemperature;
	}

	public void setHighTemperature(int highTemperature) {
		this.highTemperature = highTemperature;
	}

	public int getLowTemperature() {
		return lowTemperature;
	}

	public void setLowTemperature(int lowTemperature) {
		this.lowTemperature = lowTemperature;
	}

	public Double getPrecipitation() {
		return precipitation;
	}

	public void setPrecipitation(Double precipitation) {
		this.precipitation = precipitation;
	}

	public int getWindSpeedMph() {
		return windSpeedMph;
	}

	public void setWindSpeedMph(int windSpeedMph) {
		this.windSpeedMph = windSpeedMph;
	}

	public StationEntity getStationEntity() {
		return stationEntity;
	}

	public void setStationEntity(StationEntity stationEntity) {
		this.stationEntity = stationEntity;
	}

	@Override
	public String toString() {
		return "WeeklyWeatherEntity{" +
			(stationId != 0 ? "stationId=" + stationId + "," : "") +
			(dayOfWeek != null ? " dayOfWeek=" + dayOfWeek + "," : "") +
			(highTemperature != 0 ? "highTemperature=" + highTemperature + "," : "") +
			(lowTemperature != 0 ? "lowTemperature=" + lowTemperature + "," : "") +
			(precipitation != null ? " precipitation=" + precipitation + "," : "") +
			(windSpeedMph != 0 ? "windSpeedMph=" + windSpeedMph + "," : "") +
			(stationEntity != null ? " stationEntity=" + stationEntity + "," : "") +
			"}";
	}

}