package com.vehiclerent.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class VehiclesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private int modelYear;

	private String typeOfPowertrain;

	private int combinedFuelEconomyRate;

	private int cityFuelEconomyRate;

	private int highwayFuelEconomyRate;

	private Double costPer25Miles;

	private Double annualFuelCost;

	private String notes;

	private ArrayList<RentingHistoryEntity> rentingHistoryList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getModelYear() {
		return modelYear;
	}

	public void setModelYear(int modelYear) {
		this.modelYear = modelYear;
	}

	public String getTypeOfPowertrain() {
		return typeOfPowertrain;
	}

	public void setTypeOfPowertrain(String typeOfPowertrain) {
		this.typeOfPowertrain = typeOfPowertrain;
	}

	public int getCombinedFuelEconomyRate() {
		return combinedFuelEconomyRate;
	}

	public void setCombinedFuelEconomyRate(int combinedFuelEconomyRate) {
		this.combinedFuelEconomyRate = combinedFuelEconomyRate;
	}

	public int getCityFuelEconomyRate() {
		return cityFuelEconomyRate;
	}

	public void setCityFuelEconomyRate(int cityFuelEconomyRate) {
		this.cityFuelEconomyRate = cityFuelEconomyRate;
	}

	public int getHighwayFuelEconomyRate() {
		return highwayFuelEconomyRate;
	}

	public void setHighwayFuelEconomyRate(int highwayFuelEconomyRate) {
		this.highwayFuelEconomyRate = highwayFuelEconomyRate;
	}

	public Double getCostPer25Miles() {
		return costPer25Miles;
	}

	public void setCostPer25Miles(Double costPer25Miles) {
		this.costPer25Miles = costPer25Miles;
	}

	public Double getAnnualFuelCost() {
		return annualFuelCost;
	}

	public void setAnnualFuelCost(Double annualFuelCost) {
		this.annualFuelCost = annualFuelCost;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public ArrayList<RentingHistoryEntity> getRentingHistoryList() {
		return rentingHistoryList;
	}

	public void setRentingHistoryList(ArrayList<RentingHistoryEntity> rentingHistoryList) {
		this.rentingHistoryList = rentingHistoryList;
	}

	@Override
	public String toString() {
		return "VehiclesEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(modelYear != 0 ? "modelYear=" + modelYear + "," : "") +
			(typeOfPowertrain != null ? " typeOfPowertrain=" + typeOfPowertrain + "," : "") +
			(combinedFuelEconomyRate != 0 ? "combinedFuelEconomyRate=" + combinedFuelEconomyRate + "," : "") +
			(cityFuelEconomyRate != 0 ? "cityFuelEconomyRate=" + cityFuelEconomyRate + "," : "") +
			(highwayFuelEconomyRate != 0 ? "highwayFuelEconomyRate=" + highwayFuelEconomyRate + "," : "") +
			(costPer25Miles != null ? " costPer25Miles=" + costPer25Miles + "," : "") +
			(annualFuelCost != null ? " annualFuelCost=" + annualFuelCost + "," : "") +
			(notes != null ? " notes=" + notes + "," : "") +
			(rentingHistoryList != null ? " rentingHistoryList=" + rentingHistoryList + "," : "") +
			"}";
	}

}