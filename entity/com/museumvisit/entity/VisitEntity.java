package com.museumvisit.entity;

import java.io.Serializable;

public class VisitEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int museumId;

	private String visitorId;

	private int numOfTicket;

	private Double totalSpent;

	private VisitorEntity visitorEntity;

	private MuseumEntity museumEntity;

	public int getMuseumId() {
		return museumId;
	}

	public void setMuseumId(int museumId) {
		this.museumId = museumId;
	}

	public String getVisitorId() {
		return visitorId;
	}

	public void setVisitorId(String visitorId) {
		this.visitorId = visitorId;
	}

	public int getNumOfTicket() {
		return numOfTicket;
	}

	public void setNumOfTicket(int numOfTicket) {
		this.numOfTicket = numOfTicket;
	}

	public Double getTotalSpent() {
		return totalSpent;
	}

	public void setTotalSpent(Double totalSpent) {
		this.totalSpent = totalSpent;
	}

	public VisitorEntity getVisitorEntity() {
		return visitorEntity;
	}

	public void setVisitorEntity(VisitorEntity visitorEntity) {
		this.visitorEntity = visitorEntity;
	}

	public MuseumEntity getMuseumEntity() {
		return museumEntity;
	}

	public void setMuseumEntity(MuseumEntity museumEntity) {
		this.museumEntity = museumEntity;
	}

	@Override
	public String toString() {
		return "VisitEntity{" +
			(museumId != 0 ? "museumId=" + museumId + "," : "") +
			(visitorId != null ? " visitorId=" + visitorId + "," : "") +
			(numOfTicket != 0 ? "numOfTicket=" + numOfTicket + "," : "") +
			(totalSpent != null ? " totalSpent=" + totalSpent + "," : "") +
			(visitorEntity != null ? " visitorEntity=" + visitorEntity + "," : "") +
			(museumEntity != null ? " museumEntity=" + museumEntity + "," : "") +
			"}";
	}

}