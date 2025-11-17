package com.tvshows.entity;

import java.io.Serializable;

public class CityChannelTvShowEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int cityChannelId;

	private int tvShowId;

	private boolean isOnline;

	private boolean isFree;

	private TvShowEntity tvShowEntity;

	private CityChannelEntity cityChannelEntity;

	public int getCityChannelId() {
		return cityChannelId;
	}

	public void setCityChannelId(int cityChannelId) {
		this.cityChannelId = cityChannelId;
	}

	public int getTvShowId() {
		return tvShowId;
	}

	public void setTvShowId(int tvShowId) {
		this.tvShowId = tvShowId;
	}

	public boolean getIsOnline() {
		return isOnline;
	}

	public void setIsOnline(boolean isOnline) {
		this.isOnline = isOnline;
	}

	public boolean getIsFree() {
		return isFree;
	}

	public void setIsFree(boolean isFree) {
		this.isFree = isFree;
	}

	public TvShowEntity getTvShowEntity() {
		return tvShowEntity;
	}

	public void setTvShowEntity(TvShowEntity tvShowEntity) {
		this.tvShowEntity = tvShowEntity;
	}

	public CityChannelEntity getCityChannelEntity() {
		return cityChannelEntity;
	}

	public void setCityChannelEntity(CityChannelEntity cityChannelEntity) {
		this.cityChannelEntity = cityChannelEntity;
	}

	@Override
	public String toString() {
		return "CityChannelTvShowEntity{" +
			(cityChannelId != 0 ? "cityChannelId=" + cityChannelId + "," : "") +
			(tvShowId != 0 ? "tvShowId=" + tvShowId + "," : "") +
			(isOnline != false ? "isOnline=" + isOnline + "," : "") +
			(isFree != false ? "isFree=" + isFree + "," : "") +
			(tvShowEntity != null ? " tvShowEntity=" + tvShowEntity + "," : "") +
			(cityChannelEntity != null ? " cityChannelEntity=" + cityChannelEntity + "," : "") +
			"}";
	}

}