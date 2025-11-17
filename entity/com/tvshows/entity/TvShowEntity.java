package com.tvshows.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TvShowEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int tvShowId;

	private String tvShowName;

	private String subTittle;

	private String nextShowName;

	private String originalAirdate;

	private ArrayList<CityChannelTvShowEntity> cityChannelTvShowList;

	public int getTvShowId() {
		return tvShowId;
	}

	public void setTvShowId(int tvShowId) {
		this.tvShowId = tvShowId;
	}

	public String getTvShowName() {
		return tvShowName;
	}

	public void setTvShowName(String tvShowName) {
		this.tvShowName = tvShowName;
	}

	public String getSubTittle() {
		return subTittle;
	}

	public void setSubTittle(String subTittle) {
		this.subTittle = subTittle;
	}

	public String getNextShowName() {
		return nextShowName;
	}

	public void setNextShowName(String nextShowName) {
		this.nextShowName = nextShowName;
	}

	public String getOriginalAirdate() {
		return originalAirdate;
	}

	public void setOriginalAirdate(String originalAirdate) {
		this.originalAirdate = originalAirdate;
	}

	public ArrayList<CityChannelTvShowEntity> getCityChannelTvShowList() {
		return cityChannelTvShowList;
	}

	public void setCityChannelTvShowList(ArrayList<CityChannelTvShowEntity> cityChannelTvShowList) {
		this.cityChannelTvShowList = cityChannelTvShowList;
	}

	@Override
	public String toString() {
		return "TvShowEntity{" +
			(tvShowId != 0 ? "tvShowId=" + tvShowId + "," : "") +
			(tvShowName != null ? " tvShowName=" + tvShowName + "," : "") +
			(subTittle != null ? " subTittle=" + subTittle + "," : "") +
			(nextShowName != null ? " nextShowName=" + nextShowName + "," : "") +
			(originalAirdate != null ? " originalAirdate=" + originalAirdate + "," : "") +
			(cityChannelTvShowList != null ? " cityChannelTvShowList=" + cityChannelTvShowList + "," : "") +
			"}";
	}

}