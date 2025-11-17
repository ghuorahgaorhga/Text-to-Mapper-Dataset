package com.flight4.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AirlinesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int alid;

	private String name;

	private String iata;

	private String icao;

	private String callsign;

	private String country;

	private String active;

	private ArrayList<RoutesEntity> routesList;

	public int getAlid() {
		return alid;
	}

	public void setAlid(int alid) {
		this.alid = alid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public String getCallsign() {
		return callsign;
	}

	public void setCallsign(String callsign) {
		this.callsign = callsign;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	public ArrayList<RoutesEntity> getRoutesList() {
		return routesList;
	}

	public void setRoutesList(ArrayList<RoutesEntity> routesList) {
		this.routesList = routesList;
	}

	@Override
	public String toString() {
		return "AirlinesEntity{" +
			(alid != 0 ? "alid=" + alid + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(iata != null ? " iata=" + iata + "," : "") +
			(icao != null ? " icao=" + icao + "," : "") +
			(callsign != null ? " callsign=" + callsign + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(active != null ? " active=" + active + "," : "") +
			(routesList != null ? " routesList=" + routesList + "," : "") +
			"}";
	}

}