package com.bike1.entity;

import java.io.Serializable;

public class WeatherEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String date;

	private int maxTemperatureF;

	private int meanTemperatureF;

	private int minTemperatureF;

	private int maxDewPointF;

	private int meanDewPointF;

	private int minDewPointF;

	private int maxHumidity;

	private int meanHumidity;

	private int minHumidity;

	private Double maxSeaLevelPressureInches;

	private Double meanSeaLevelPressureInches;

	private Double minSeaLevelPressureInches;

	private int maxVisibilityMiles;

	private int meanVisibilityMiles;

	private int minVisibilityMiles;

	private int maxWindSpeedMph;

	private int meanWindSpeedMph;

	private int maxGustSpeedMph;

	private int precipitationInches;

	private int cloudCover;

	private String events;

	private int windDirDegrees;

	private int zipCode;

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public int getMaxTemperatureF() {
		return maxTemperatureF;
	}

	public void setMaxTemperatureF(int maxTemperatureF) {
		this.maxTemperatureF = maxTemperatureF;
	}

	public int getMeanTemperatureF() {
		return meanTemperatureF;
	}

	public void setMeanTemperatureF(int meanTemperatureF) {
		this.meanTemperatureF = meanTemperatureF;
	}

	public int getMinTemperatureF() {
		return minTemperatureF;
	}

	public void setMinTemperatureF(int minTemperatureF) {
		this.minTemperatureF = minTemperatureF;
	}

	public int getMaxDewPointF() {
		return maxDewPointF;
	}

	public void setMaxDewPointF(int maxDewPointF) {
		this.maxDewPointF = maxDewPointF;
	}

	public int getMeanDewPointF() {
		return meanDewPointF;
	}

	public void setMeanDewPointF(int meanDewPointF) {
		this.meanDewPointF = meanDewPointF;
	}

	public int getMinDewPointF() {
		return minDewPointF;
	}

	public void setMinDewPointF(int minDewPointF) {
		this.minDewPointF = minDewPointF;
	}

	public int getMaxHumidity() {
		return maxHumidity;
	}

	public void setMaxHumidity(int maxHumidity) {
		this.maxHumidity = maxHumidity;
	}

	public int getMeanHumidity() {
		return meanHumidity;
	}

	public void setMeanHumidity(int meanHumidity) {
		this.meanHumidity = meanHumidity;
	}

	public int getMinHumidity() {
		return minHumidity;
	}

	public void setMinHumidity(int minHumidity) {
		this.minHumidity = minHumidity;
	}

	public Double getMaxSeaLevelPressureInches() {
		return maxSeaLevelPressureInches;
	}

	public void setMaxSeaLevelPressureInches(Double maxSeaLevelPressureInches) {
		this.maxSeaLevelPressureInches = maxSeaLevelPressureInches;
	}

	public Double getMeanSeaLevelPressureInches() {
		return meanSeaLevelPressureInches;
	}

	public void setMeanSeaLevelPressureInches(Double meanSeaLevelPressureInches) {
		this.meanSeaLevelPressureInches = meanSeaLevelPressureInches;
	}

	public Double getMinSeaLevelPressureInches() {
		return minSeaLevelPressureInches;
	}

	public void setMinSeaLevelPressureInches(Double minSeaLevelPressureInches) {
		this.minSeaLevelPressureInches = minSeaLevelPressureInches;
	}

	public int getMaxVisibilityMiles() {
		return maxVisibilityMiles;
	}

	public void setMaxVisibilityMiles(int maxVisibilityMiles) {
		this.maxVisibilityMiles = maxVisibilityMiles;
	}

	public int getMeanVisibilityMiles() {
		return meanVisibilityMiles;
	}

	public void setMeanVisibilityMiles(int meanVisibilityMiles) {
		this.meanVisibilityMiles = meanVisibilityMiles;
	}

	public int getMinVisibilityMiles() {
		return minVisibilityMiles;
	}

	public void setMinVisibilityMiles(int minVisibilityMiles) {
		this.minVisibilityMiles = minVisibilityMiles;
	}

	public int getMaxWindSpeedMph() {
		return maxWindSpeedMph;
	}

	public void setMaxWindSpeedMph(int maxWindSpeedMph) {
		this.maxWindSpeedMph = maxWindSpeedMph;
	}

	public int getMeanWindSpeedMph() {
		return meanWindSpeedMph;
	}

	public void setMeanWindSpeedMph(int meanWindSpeedMph) {
		this.meanWindSpeedMph = meanWindSpeedMph;
	}

	public int getMaxGustSpeedMph() {
		return maxGustSpeedMph;
	}

	public void setMaxGustSpeedMph(int maxGustSpeedMph) {
		this.maxGustSpeedMph = maxGustSpeedMph;
	}

	public int getPrecipitationInches() {
		return precipitationInches;
	}

	public void setPrecipitationInches(int precipitationInches) {
		this.precipitationInches = precipitationInches;
	}

	public int getCloudCover() {
		return cloudCover;
	}

	public void setCloudCover(int cloudCover) {
		this.cloudCover = cloudCover;
	}

	public String getEvents() {
		return events;
	}

	public void setEvents(String events) {
		this.events = events;
	}

	public int getWindDirDegrees() {
		return windDirDegrees;
	}

	public void setWindDirDegrees(int windDirDegrees) {
		this.windDirDegrees = windDirDegrees;
	}

	public int getZipCode() {
		return zipCode;
	}

	public void setZipCode(int zipCode) {
		this.zipCode = zipCode;
	}

	@Override
	public String toString() {
		return "WeatherEntity{" +
			(date != null ? " date=" + date + "," : "") +
			(maxTemperatureF != 0 ? "maxTemperatureF=" + maxTemperatureF + "," : "") +
			(meanTemperatureF != 0 ? "meanTemperatureF=" + meanTemperatureF + "," : "") +
			(minTemperatureF != 0 ? "minTemperatureF=" + minTemperatureF + "," : "") +
			(maxDewPointF != 0 ? "maxDewPointF=" + maxDewPointF + "," : "") +
			(meanDewPointF != 0 ? "meanDewPointF=" + meanDewPointF + "," : "") +
			(minDewPointF != 0 ? "minDewPointF=" + minDewPointF + "," : "") +
			(maxHumidity != 0 ? "maxHumidity=" + maxHumidity + "," : "") +
			(meanHumidity != 0 ? "meanHumidity=" + meanHumidity + "," : "") +
			(minHumidity != 0 ? "minHumidity=" + minHumidity + "," : "") +
			(maxSeaLevelPressureInches != null ? " maxSeaLevelPressureInches=" + maxSeaLevelPressureInches + "," : "") +
			(meanSeaLevelPressureInches != null ? " meanSeaLevelPressureInches=" + meanSeaLevelPressureInches + "," : "") +
			(minSeaLevelPressureInches != null ? " minSeaLevelPressureInches=" + minSeaLevelPressureInches + "," : "") +
			(maxVisibilityMiles != 0 ? "maxVisibilityMiles=" + maxVisibilityMiles + "," : "") +
			(meanVisibilityMiles != 0 ? "meanVisibilityMiles=" + meanVisibilityMiles + "," : "") +
			(minVisibilityMiles != 0 ? "minVisibilityMiles=" + minVisibilityMiles + "," : "") +
			(maxWindSpeedMph != 0 ? "maxWindSpeedMph=" + maxWindSpeedMph + "," : "") +
			(meanWindSpeedMph != 0 ? "meanWindSpeedMph=" + meanWindSpeedMph + "," : "") +
			(maxGustSpeedMph != 0 ? "maxGustSpeedMph=" + maxGustSpeedMph + "," : "") +
			(precipitationInches != 0 ? "precipitationInches=" + precipitationInches + "," : "") +
			(cloudCover != 0 ? "cloudCover=" + cloudCover + "," : "") +
			(events != null ? " events=" + events + "," : "") +
			(windDirDegrees != 0 ? "windDirDegrees=" + windDirDegrees + "," : "") +
			(zipCode != 0 ? "zipCode=" + zipCode + "," : "") +
			"}";
	}

}