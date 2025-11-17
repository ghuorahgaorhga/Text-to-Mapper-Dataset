package com.flight1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AircraftEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double aid;

	private String name;

	private Double distance;

	private ArrayList<FlightEntity> flightList;

	private ArrayList<EmployeeEntity> employeeList;

	public Double getAid() {
		return aid;
	}

	public void setAid(Double aid) {
		this.aid = aid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getDistance() {
		return distance;
	}

	public void setDistance(Double distance) {
		this.distance = distance;
	}

	public ArrayList<FlightEntity> getFlightList() {
		return flightList;
	}

	public void setFlightList(ArrayList<FlightEntity> flightList) {
		this.flightList = flightList;
	}

	public ArrayList<EmployeeEntity> getEmployeeList() {
		return employeeList;
	}

	public void setEmployeeList(ArrayList<EmployeeEntity> employeeList) {
		this.employeeList = employeeList;
	}

	@Override
	public String toString() {
		return "AircraftEntity{" +
			(aid != null ? " aid=" + aid + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(distance != null ? " distance=" + distance + "," : "") +
			(flightList != null ? " flightList=" + flightList + "," : "") +
			(employeeList != null ? " employeeList=" + employeeList + "," : "") +
			"}";
	}

}