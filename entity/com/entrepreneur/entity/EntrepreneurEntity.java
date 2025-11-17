package com.entrepreneur.entity;

import java.io.Serializable;

public class EntrepreneurEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int entrepreneurId;

	private int peopleId;

	private String company;

	private Double moneyRequested;

	private String investor;

	private PeopleEntity peopleEntity;

	public int getEntrepreneurId() {
		return entrepreneurId;
	}

	public void setEntrepreneurId(int entrepreneurId) {
		this.entrepreneurId = entrepreneurId;
	}

	public int getPeopleId() {
		return peopleId;
	}

	public void setPeopleId(int peopleId) {
		this.peopleId = peopleId;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public Double getMoneyRequested() {
		return moneyRequested;
	}

	public void setMoneyRequested(Double moneyRequested) {
		this.moneyRequested = moneyRequested;
	}

	public String getInvestor() {
		return investor;
	}

	public void setInvestor(String investor) {
		this.investor = investor;
	}

	public PeopleEntity getPeopleEntity() {
		return peopleEntity;
	}

	public void setPeopleEntity(PeopleEntity peopleEntity) {
		this.peopleEntity = peopleEntity;
	}

	@Override
	public String toString() {
		return "EntrepreneurEntity{" +
			(entrepreneurId != 0 ? "entrepreneurId=" + entrepreneurId + "," : "") +
			(peopleId != 0 ? "peopleId=" + peopleId + "," : "") +
			(company != null ? " company=" + company + "," : "") +
			(moneyRequested != null ? " moneyRequested=" + moneyRequested + "," : "") +
			(investor != null ? " investor=" + investor + "," : "") +
			(peopleEntity != null ? " peopleEntity=" + peopleEntity + "," : "") +
			"}";
	}

}