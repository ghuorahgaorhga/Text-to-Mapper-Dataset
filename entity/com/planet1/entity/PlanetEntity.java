package com.planet1.entity;

import java.io.Serializable;

public class PlanetEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int planetID;

	private String name;

	private Double coordinates;

	private ShipmentEntity shipmentEntity;

	private HasClearanceEntity hasClearanceEntity;

	public int getPlanetID() {
		return planetID;
	}

	public void setPlanetID(int planetID) {
		this.planetID = planetID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getCoordinates() {
		return coordinates;
	}

	public void setCoordinates(Double coordinates) {
		this.coordinates = coordinates;
	}

	public ShipmentEntity getShipmentEntity() {
		return shipmentEntity;
	}

	public void setShipmentEntity(ShipmentEntity shipmentEntity) {
		this.shipmentEntity = shipmentEntity;
	}

	public HasClearanceEntity getHasClearanceEntity() {
		return hasClearanceEntity;
	}

	public void setHasClearanceEntity(HasClearanceEntity hasClearanceEntity) {
		this.hasClearanceEntity = hasClearanceEntity;
	}

	@Override
	public String toString() {
		return "PlanetEntity{" +
			(planetID != 0 ? "planetID=" + planetID + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(coordinates != null ? " coordinates=" + coordinates + "," : "") +
			(shipmentEntity != null ? " shipmentEntity=" + shipmentEntity + "," : "") +
			(hasClearanceEntity != null ? " hasClearanceEntity=" + hasClearanceEntity + "," : "") +
			"}";
	}

}