package com.flightcompany.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class OperateCompanyEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private String type;

	private String principalActivities;

	private String incorporatedIn;

	private Double groupEquityShareholding;

	private ArrayList<FlightEntity> flightList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getPrincipalActivities() {
		return principalActivities;
	}

	public void setPrincipalActivities(String principalActivities) {
		this.principalActivities = principalActivities;
	}

	public String getIncorporatedIn() {
		return incorporatedIn;
	}

	public void setIncorporatedIn(String incorporatedIn) {
		this.incorporatedIn = incorporatedIn;
	}

	public Double getGroupEquityShareholding() {
		return groupEquityShareholding;
	}

	public void setGroupEquityShareholding(Double groupEquityShareholding) {
		this.groupEquityShareholding = groupEquityShareholding;
	}

	public ArrayList<FlightEntity> getFlightList() {
		return flightList;
	}

	public void setFlightList(ArrayList<FlightEntity> flightList) {
		this.flightList = flightList;
	}

	@Override
	public String toString() {
		return "OperateCompanyEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(type != null ? " type=" + type + "," : "") +
			(principalActivities != null ? " principalActivities=" + principalActivities + "," : "") +
			(incorporatedIn != null ? " incorporatedIn=" + incorporatedIn + "," : "") +
			(groupEquityShareholding != null ? " groupEquityShareholding=" + groupEquityShareholding + "," : "") +
			(flightList != null ? " flightList=" + flightList + "," : "") +
			"}";
	}

}