package com.regionbuilding.entity;

import java.io.Serializable;

public class RegionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int regionId;

	private String name;

	private String capital;

	private int area;

	private int population;

	private BuildingEntity buildingEntity;

	public int getRegionId() {
		return regionId;
	}

	public void setRegionId(int regionId) {
		this.regionId = regionId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCapital() {
		return capital;
	}

	public void setCapital(String capital) {
		this.capital = capital;
	}

	public int getArea() {
		return area;
	}

	public void setArea(int area) {
		this.area = area;
	}

	public int getPopulation() {
		return population;
	}

	public void setPopulation(int population) {
		this.population = population;
	}

	public BuildingEntity getBuildingEntity() {
		return buildingEntity;
	}

	public void setBuildingEntity(BuildingEntity buildingEntity) {
		this.buildingEntity = buildingEntity;
	}

	@Override
	public String toString() {
		return "RegionEntity{" +
			(regionId != 0 ? "regionId=" + regionId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(capital != null ? " capital=" + capital + "," : "") +
			(area != 0 ? "area=" + area + "," : "") +
			(population != 0 ? "population=" + population + "," : "") +
			(buildingEntity != null ? " buildingEntity=" + buildingEntity + "," : "") +
			"}";
	}

}