package com.sakila1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CityEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int cityId;

	private String city;

	private int countryId;

	private String lastUpdate;

	private ArrayList<AddressEntity> addressList;

	private CountryEntity countryEntity;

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

	public int getCountryId() {
		return countryId;
	}

	public void setCountryId(int countryId) {
		this.countryId = countryId;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public ArrayList<AddressEntity> getAddressList() {
		return addressList;
	}

	public void setAddressList(ArrayList<AddressEntity> addressList) {
		this.addressList = addressList;
	}

	public CountryEntity getCountryEntity() {
		return countryEntity;
	}

	public void setCountryEntity(CountryEntity countryEntity) {
		this.countryEntity = countryEntity;
	}

	@Override
	public String toString() {
		return "CityEntity{" +
			(cityId != 0 ? "cityId=" + cityId + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(countryId != 0 ? "countryId=" + countryId + "," : "") +
			(lastUpdate != null ? " lastUpdate=" + lastUpdate + "," : "") +
			(addressList != null ? " addressList=" + addressList + "," : "") +
			(countryEntity != null ? " countryEntity=" + countryEntity + "," : "") +
			"}";
	}

}