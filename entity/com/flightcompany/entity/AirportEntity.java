package com.flightcompany.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AirportEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String city;

	private String country;

	private String iATA;

	private String iCAO;

	private String name;

	private ArrayList<FlightEntity> flightList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getIATA() {
		return iATA;
	}

	public void setIATA(String iATA) {
		this.iATA = iATA;
	}

	public String getICAO() {
		return iCAO;
	}

	public void setICAO(String iCAO) {
		this.iCAO = iCAO;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<FlightEntity> getFlightList() {
		return flightList;
	}

	public void setFlightList(ArrayList<FlightEntity> flightList) {
		this.flightList = flightList;
	}

	@Override
	public String toString() {
		return "AirportEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(iATA != null ? " iATA=" + iATA + "," : "") +
			(iCAO != null ? " iCAO=" + iCAO + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(flightList != null ? " flightList=" + flightList + "," : "") +
			"}";
	}

}