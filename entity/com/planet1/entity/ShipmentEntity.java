package com.planet1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ShipmentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int shipmentID;

	private String date;

	private int manager;

	private int planet;

	private PlanetEntity planetEntity;

	private EmployeeEntity employeeEntity;

	private ArrayList<PackageEntity> packageList;

	public int getShipmentID() {
		return shipmentID;
	}

	public void setShipmentID(int shipmentID) {
		this.shipmentID = shipmentID;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public int getManager() {
		return manager;
	}

	public void setManager(int manager) {
		this.manager = manager;
	}

	public int getPlanet() {
		return planet;
	}

	public void setPlanet(int planet) {
		this.planet = planet;
	}

	public PlanetEntity getPlanetEntity() {
		return planetEntity;
	}

	public void setPlanetEntity(PlanetEntity planetEntity) {
		this.planetEntity = planetEntity;
	}

	public EmployeeEntity getEmployeeEntity() {
		return employeeEntity;
	}

	public void setEmployeeEntity(EmployeeEntity employeeEntity) {
		this.employeeEntity = employeeEntity;
	}

	public ArrayList<PackageEntity> getPackageList() {
		return packageList;
	}

	public void setPackageList(ArrayList<PackageEntity> packageList) {
		this.packageList = packageList;
	}

	@Override
	public String toString() {
		return "ShipmentEntity{" +
			(shipmentID != 0 ? "shipmentID=" + shipmentID + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(manager != 0 ? "manager=" + manager + "," : "") +
			(planet != 0 ? "planet=" + planet + "," : "") +
			(planetEntity != null ? " planetEntity=" + planetEntity + "," : "") +
			(employeeEntity != null ? " employeeEntity=" + employeeEntity + "," : "") +
			(packageList != null ? " packageList=" + packageList + "," : "") +
			"}";
	}

}