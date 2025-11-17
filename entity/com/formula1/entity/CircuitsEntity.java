package com.formula1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CircuitsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int circuitId;

	private String circuitRef;

	private String name;

	private String location;

	private String country;

	private Double lat;

	private Double lng;

	private String alt;

	private String url;

	private ArrayList<RacesEntity> racesList;

	public int getCircuitId() {
		return circuitId;
	}

	public void setCircuitId(int circuitId) {
		this.circuitId = circuitId;
	}

	public String getCircuitRef() {
		return circuitRef;
	}

	public void setCircuitRef(String circuitRef) {
		this.circuitRef = circuitRef;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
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

	public String getAlt() {
		return alt;
	}

	public void setAlt(String alt) {
		this.alt = alt;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public ArrayList<RacesEntity> getRacesList() {
		return racesList;
	}

	public void setRacesList(ArrayList<RacesEntity> racesList) {
		this.racesList = racesList;
	}

	@Override
	public String toString() {
		return "CircuitsEntity{" +
			(circuitId != 0 ? "circuitId=" + circuitId + "," : "") +
			(circuitRef != null ? " circuitRef=" + circuitRef + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(lat != null ? " lat=" + lat + "," : "") +
			(lng != null ? " lng=" + lng + "," : "") +
			(alt != null ? " alt=" + alt + "," : "") +
			(url != null ? " url=" + url + "," : "") +
			(racesList != null ? " racesList=" + racesList + "," : "") +
			"}";
	}

}