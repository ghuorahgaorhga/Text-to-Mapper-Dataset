package com.solvencyii.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class FinancesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int financeId;

	private String otherDetails;

	private ArrayList<EventsEntity> eventsList;

	public int getFinanceId() {
		return financeId;
	}

	public void setFinanceId(int financeId) {
		this.financeId = financeId;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ArrayList<EventsEntity> getEventsList() {
		return eventsList;
	}

	public void setEventsList(ArrayList<EventsEntity> eventsList) {
		this.eventsList = eventsList;
	}

	@Override
	public String toString() {
		return "FinancesEntity{" +
			(financeId != 0 ? "financeId=" + financeId + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(eventsList != null ? " eventsList=" + eventsList + "," : "") +
			"}";
	}

}