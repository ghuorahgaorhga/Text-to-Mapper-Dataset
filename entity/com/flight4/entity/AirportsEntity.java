package com.flight4.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AirportsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int apid;

	private String name;

	private String city;

	private String country;

	private Double x;

	private Double y;

	private long elevation;

	private String iata;

	private String icao;

	private ArrayList<RoutesEntity> routesList;

	public int getApid() {
		return apid;
	}

	public void setApid(int apid) {
		this.apid = apid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public Double getX() {
		return x;
	}

	public void setX(Double x) {
		this.x = x;
	}

	public Double getY() {
		return y;
	}

	public void setY(Double y) {
		this.y = y;
	}

	public long getElevation() {
		return elevation;
	}

	public void setElevation(long elevation) {
		this.elevation = elevation;
	}

	public String getIata() {
		return iata;
	}

	public void setIata(String iata) {
		this.iata = iata;
	}

	public String getIcao() {
		return icao;
	}

	public void setIcao(String icao) {
		this.icao = icao;
	}

	public ArrayList<RoutesEntity> getRoutesList() {
		return routesList;
	}

	public void setRoutesList(ArrayList<RoutesEntity> routesList) {
		this.routesList = routesList;
	}

	@Override
	public String toString() {
		return "AirportsEntity{" +
			(apid != 0 ? "apid=" + apid + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(x != null ? " x=" + x + "," : "") +
			(y != null ? " y=" + y + "," : "") +
			(elevation != 0 ? "elevation=" + elevation + "," : "") +
			(iata != null ? " iata=" + iata + "," : "") +
			(icao != null ? " icao=" + icao + "," : "") +
			(routesList != null ? " routesList=" + routesList + "," : "") +
			"}";
	}

}