package com.companyemployee.entity;

import java.io.Serializable;

public class EmploymentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int companyId;

	private int peopleId;

	private int yearWorking;

	private PeopleEntity peopleEntity;

	private CompanyEntity companyEntity;

	public int getCompanyId() {
		return companyId;
	}

	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}

	public int getPeopleId() {
		return peopleId;
	}

	public void setPeopleId(int peopleId) {
		this.peopleId = peopleId;
	}

	public int getYearWorking() {
		return yearWorking;
	}

	public void setYearWorking(int yearWorking) {
		this.yearWorking = yearWorking;
	}

	public PeopleEntity getPeopleEntity() {
		return peopleEntity;
	}

	public void setPeopleEntity(PeopleEntity peopleEntity) {
		this.peopleEntity = peopleEntity;
	}

	public CompanyEntity getCompanyEntity() {
		return companyEntity;
	}

	public void setCompanyEntity(CompanyEntity companyEntity) {
		this.companyEntity = companyEntity;
	}

	@Override
	public String toString() {
		return "EmploymentEntity{" +
			(companyId != 0 ? "companyId=" + companyId + "," : "") +
			(peopleId != 0 ? "peopleId=" + peopleId + "," : "") +
			(yearWorking != 0 ? "yearWorking=" + yearWorking + "," : "") +
			(peopleEntity != null ? " peopleEntity=" + peopleEntity + "," : "") +
			(companyEntity != null ? " companyEntity=" + companyEntity + "," : "") +
			"}";
	}

}