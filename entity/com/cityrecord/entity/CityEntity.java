package com.cityrecord.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CityEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int cityId;

	private String city;

	private String hanzi;

	private String hanyuPinyin;

	private int regionalPopulation;

	private Double gDP;

	private TemperatureEntity temperatureEntity;

	private ArrayList<HostingCityEntity> hostingCityList;

	public int getCityId() {
		return cityId;
	}

	public void setCityId(int cityId) {
		this.cityId = cityId;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getHanzi() {
		return hanzi;
	}

	public void setHanzi(String hanzi) {
		this.hanzi = hanzi;
	}

	public String getHanyuPinyin() {
		return hanyuPinyin;
	}

	public void setHanyuPinyin(String hanyuPinyin) {
		this.hanyuPinyin = hanyuPinyin;
	}

	public int getRegionalPopulation() {
		return regionalPopulation;
	}

	public void setRegionalPopulation(int regionalPopulation) {
		this.regionalPopulation = regionalPopulation;
	}

	public Double getGDP() {
		return gDP;
	}

	public void setGDP(Double gDP) {
		this.gDP = gDP;
	}

	public TemperatureEntity getTemperatureEntity() {
		return temperatureEntity;
	}

	public void setTemperatureEntity(TemperatureEntity temperatureEntity) {
		this.temperatureEntity = temperatureEntity;
	}

	public ArrayList<HostingCityEntity> getHostingCityList() {
		return hostingCityList;
	}

	public void setHostingCityList(ArrayList<HostingCityEntity> hostingCityList) {
		this.hostingCityList = hostingCityList;
	}

	@Override
	public String toString() {
		return "CityEntity{" +
			(cityId != 0 ? "cityId=" + cityId + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(hanzi != null ? " hanzi=" + hanzi + "," : "") +
			(hanyuPinyin != null ? " hanyuPinyin=" + hanyuPinyin + "," : "") +
			(regionalPopulation != 0 ? "regionalPopulation=" + regionalPopulation + "," : "") +
			(gDP != null ? " gDP=" + gDP + "," : "") +
			(temperatureEntity != null ? " temperatureEntity=" + temperatureEntity + "," : "") +
			(hostingCityList != null ? " hostingCityList=" + hostingCityList + "," : "") +
			"}";
	}

}