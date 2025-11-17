package com.companyemployee.entity;

import java.io.Serializable;

public class CompanyEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double companyId;

	private String name;

	private String headquarters;

	private String industry;

	private Double salesInBillion;

	private Double profitsInBillion;

	private Double assetsInBillion;

	private Double marketValueInBillion;

	private EmploymentEntity employmentEntity;

	public Double getCompanyId() {
		return companyId;
	}

	public void setCompanyId(Double companyId) {
		this.companyId = companyId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getHeadquarters() {
		return headquarters;
	}

	public void setHeadquarters(String headquarters) {
		this.headquarters = headquarters;
	}

	public String getIndustry() {
		return industry;
	}

	public void setIndustry(String industry) {
		this.industry = industry;
	}

	public Double getSalesInBillion() {
		return salesInBillion;
	}

	public void setSalesInBillion(Double salesInBillion) {
		this.salesInBillion = salesInBillion;
	}

	public Double getProfitsInBillion() {
		return profitsInBillion;
	}

	public void setProfitsInBillion(Double profitsInBillion) {
		this.profitsInBillion = profitsInBillion;
	}

	public Double getAssetsInBillion() {
		return assetsInBillion;
	}

	public void setAssetsInBillion(Double assetsInBillion) {
		this.assetsInBillion = assetsInBillion;
	}

	public Double getMarketValueInBillion() {
		return marketValueInBillion;
	}

	public void setMarketValueInBillion(Double marketValueInBillion) {
		this.marketValueInBillion = marketValueInBillion;
	}

	public EmploymentEntity getEmploymentEntity() {
		return employmentEntity;
	}

	public void setEmploymentEntity(EmploymentEntity employmentEntity) {
		this.employmentEntity = employmentEntity;
	}

	@Override
	public String toString() {
		return "CompanyEntity{" +
			(companyId != null ? " companyId=" + companyId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(headquarters != null ? " headquarters=" + headquarters + "," : "") +
			(industry != null ? " industry=" + industry + "," : "") +
			(salesInBillion != null ? " salesInBillion=" + salesInBillion + "," : "") +
			(profitsInBillion != null ? " profitsInBillion=" + profitsInBillion + "," : "") +
			(assetsInBillion != null ? " assetsInBillion=" + assetsInBillion + "," : "") +
			(marketValueInBillion != null ? " marketValueInBillion=" + marketValueInBillion + "," : "") +
			(employmentEntity != null ? " employmentEntity=" + employmentEntity + "," : "") +
			"}";
	}

}