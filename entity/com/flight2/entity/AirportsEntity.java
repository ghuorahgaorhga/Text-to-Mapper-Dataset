package com.flight2.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AirportsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String city;

	private String airportCode;

	private String airportName;

	private String country;

	private String countryAbbrev;

	private ArrayList<FlightsEntity> flightsList;

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getAirportCode() {
		return airportCode;
	}

	public void setAirportCode(String airportCode) {
		this.airportCode = airportCode;
	}

	public String getAirportName() {
		return airportName;
	}

	public void setAirportName(String airportName) {
		this.airportName = airportName;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getCountryAbbrev() {
		return countryAbbrev;
	}

	public void setCountryAbbrev(String countryAbbrev) {
		this.countryAbbrev = countryAbbrev;
	}

	public ArrayList<FlightsEntity> getFlightsList() {
		return flightsList;
	}

	public void setFlightsList(ArrayList<FlightsEntity> flightsList) {
		this.flightsList = flightsList;
	}

	@Override
	public String toString() {
		return "AirportsEntity{" +
			(city != null ? " city=" + city + "," : "") +
			(airportCode != null ? " airportCode=" + airportCode + "," : "") +
			(airportName != null ? " airportName=" + airportName + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(countryAbbrev != null ? " countryAbbrev=" + countryAbbrev + "," : "") +
			(flightsList != null ? " flightsList=" + flightsList + "," : "") +
			"}";
	}

}