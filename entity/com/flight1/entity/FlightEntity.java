package com.flight1.entity;

import java.io.Serializable;

public class FlightEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double flno;

	private String origin;

	private String destination;

	private Double distance;

	private String departureDate;

	private String arrivalDate;

	private Double price;

	private Double aid;

	private AircraftEntity aircraftEntity;

	public Double getFlno() {
		return flno;
	}

	public void setFlno(Double flno) {
		this.flno = flno;
	}

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public Double getDistance() {
		return distance;
	}

	public void setDistance(Double distance) {
		this.distance = distance;
	}

	public String getDepartureDate() {
		return departureDate;
	}

	public void setDepartureDate(String departureDate) {
		this.departureDate = departureDate;
	}

	public String getArrivalDate() {
		return arrivalDate;
	}

	public void setArrivalDate(String arrivalDate) {
		this.arrivalDate = arrivalDate;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Double getAid() {
		return aid;
	}

	public void setAid(Double aid) {
		this.aid = aid;
	}

	public AircraftEntity getAircraftEntity() {
		return aircraftEntity;
	}

	public void setAircraftEntity(AircraftEntity aircraftEntity) {
		this.aircraftEntity = aircraftEntity;
	}

	@Override
	public String toString() {
		return "FlightEntity{" +
			(flno != null ? " flno=" + flno + "," : "") +
			(origin != null ? " origin=" + origin + "," : "") +
			(destination != null ? " destination=" + destination + "," : "") +
			(distance != null ? " distance=" + distance + "," : "") +
			(departureDate != null ? " departureDate=" + departureDate + "," : "") +
			(arrivalDate != null ? " arrivalDate=" + arrivalDate + "," : "") +
			(price != null ? " price=" + price + "," : "") +
			(aid != null ? " aid=" + aid + "," : "") +
			(aircraftEntity != null ? " aircraftEntity=" + aircraftEntity + "," : "") +
			"}";
	}

}