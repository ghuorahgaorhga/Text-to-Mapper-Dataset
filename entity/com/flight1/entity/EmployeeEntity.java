package com.flight1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class EmployeeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double eid;

	private String name;

	private Double salary;

	private ArrayList<AircraftEntity> aircraftList;

	public Double getEid() {
		return eid;
	}

	public void setEid(Double eid) {
		this.eid = eid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

	public ArrayList<AircraftEntity> getAircraftList() {
		return aircraftList;
	}

	public void setAircraftList(ArrayList<AircraftEntity> aircraftList) {
		this.aircraftList = aircraftList;
	}

	@Override
	public String toString() {
		return "EmployeeEntity{" +
			(eid != null ? " eid=" + eid + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(salary != null ? " salary=" + salary + "," : "") +
			(aircraftList != null ? " aircraftList=" + aircraftList + "," : "") +
			"}";
	}

}