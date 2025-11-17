package com.tvshows.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CityChannelEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int iD;

	private String city;

	private String stationName;

	private Double ownedSince;

	private String affiliation;

	private ArrayList<CityChannelRadioEntity> cityChannelRadioList;

	private CityChannelTvShowEntity cityChannelTvShowEntity;

	public int getID() {
		return iD;
	}

	public void setID(int iD) {
		this.iD = iD;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getStationName() {
		return stationName;
	}

	public void setStationName(String stationName) {
		this.stationName = stationName;
	}

	public Double getOwnedSince() {
		return ownedSince;
	}

	public void setOwnedSince(Double ownedSince) {
		this.ownedSince = ownedSince;
	}

	public String getAffiliation() {
		return affiliation;
	}

	public void setAffiliation(String affiliation) {
		this.affiliation = affiliation;
	}

	public ArrayList<CityChannelRadioEntity> getCityChannelRadioList() {
		return cityChannelRadioList;
	}

	public void setCityChannelRadioList(ArrayList<CityChannelRadioEntity> cityChannelRadioList) {
		this.cityChannelRadioList = cityChannelRadioList;
	}

	public CityChannelTvShowEntity getCityChannelTvShowEntity() {
		return cityChannelTvShowEntity;
	}

	public void setCityChannelTvShowEntity(CityChannelTvShowEntity cityChannelTvShowEntity) {
		this.cityChannelTvShowEntity = cityChannelTvShowEntity;
	}

	@Override
	public String toString() {
		return "CityChannelEntity{" +
			(iD != 0 ? "iD=" + iD + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(stationName != null ? " stationName=" + stationName + "," : "") +
			(ownedSince != null ? " ownedSince=" + ownedSince + "," : "") +
			(affiliation != null ? " affiliation=" + affiliation + "," : "") +
			(cityChannelRadioList != null ? " cityChannelRadioList=" + cityChannelRadioList + "," : "") +
			(cityChannelTvShowEntity != null ? " cityChannelTvShowEntity=" + cityChannelTvShowEntity + "," : "") +
			"}";
	}

}