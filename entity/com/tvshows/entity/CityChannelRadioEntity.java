package com.tvshows.entity;

import java.io.Serializable;

public class CityChannelRadioEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int cityChannelId;

	private int radioId;

	private boolean isOnline;

	private RadioEntity radioEntity;

	private CityChannelEntity cityChannelEntity;

	public int getCityChannelId() {
		return cityChannelId;
	}

	public void setCityChannelId(int cityChannelId) {
		this.cityChannelId = cityChannelId;
	}

	public int getRadioId() {
		return radioId;
	}

	public void setRadioId(int radioId) {
		this.radioId = radioId;
	}

	public boolean getIsOnline() {
		return isOnline;
	}

	public void setIsOnline(boolean isOnline) {
		this.isOnline = isOnline;
	}

	public RadioEntity getRadioEntity() {
		return radioEntity;
	}

	public void setRadioEntity(RadioEntity radioEntity) {
		this.radioEntity = radioEntity;
	}

	public CityChannelEntity getCityChannelEntity() {
		return cityChannelEntity;
	}

	public void setCityChannelEntity(CityChannelEntity cityChannelEntity) {
		this.cityChannelEntity = cityChannelEntity;
	}

	@Override
	public String toString() {
		return "CityChannelRadioEntity{" +
			(cityChannelId != 0 ? "cityChannelId=" + cityChannelId + "," : "") +
			(radioId != 0 ? "radioId=" + radioId + "," : "") +
			(isOnline != false ? "isOnline=" + isOnline + "," : "") +
			(radioEntity != null ? " radioEntity=" + radioEntity + "," : "") +
			(cityChannelEntity != null ? " cityChannelEntity=" + cityChannelEntity + "," : "") +
			"}";
	}

}