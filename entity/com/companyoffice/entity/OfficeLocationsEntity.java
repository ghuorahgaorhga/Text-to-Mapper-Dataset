package com.companyoffice.entity;

import java.io.Serializable;

public class OfficeLocationsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int buildingId;

	private int companyId;

	private int moveInYear;

	private CompaniesEntity companiesEntity;

	private BuildingsEntity buildingsEntity;

	public int getBuildingId() {
		return buildingId;
	}

	public void setBuildingId(int buildingId) {
		this.buildingId = buildingId;
	}

	public int getCompanyId() {
		return companyId;
	}

	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}

	public int getMoveInYear() {
		return moveInYear;
	}

	public void setMoveInYear(int moveInYear) {
		this.moveInYear = moveInYear;
	}

	public CompaniesEntity getCompaniesEntity() {
		return companiesEntity;
	}

	public void setCompaniesEntity(CompaniesEntity companiesEntity) {
		this.companiesEntity = companiesEntity;
	}

	public BuildingsEntity getBuildingsEntity() {
		return buildingsEntity;
	}

	public void setBuildingsEntity(BuildingsEntity buildingsEntity) {
		this.buildingsEntity = buildingsEntity;
	}

	@Override
	public String toString() {
		return "OfficeLocationsEntity{" +
			(buildingId != 0 ? "buildingId=" + buildingId + "," : "") +
			(companyId != 0 ? "companyId=" + companyId + "," : "") +
			(moveInYear != 0 ? "moveInYear=" + moveInYear + "," : "") +
			(companiesEntity != null ? " companiesEntity=" + companiesEntity + "," : "") +
			(buildingsEntity != null ? " buildingsEntity=" + buildingsEntity + "," : "") +
			"}";
	}

}