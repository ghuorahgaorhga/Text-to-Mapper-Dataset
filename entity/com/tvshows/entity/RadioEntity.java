package com.tvshows.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RadioEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int radioId;

	private String transmitter;

	private String radioMhz;

	private String FMMhz;

	private String rnaGMhz;

	private String lyricFmMhz;

	private String eRPKw;

	private ArrayList<CityChannelRadioEntity> cityChannelRadioList;

	public int getRadioId() {
		return radioId;
	}

	public void setRadioId(int radioId) {
		this.radioId = radioId;
	}

	public String getTransmitter() {
		return transmitter;
	}

	public void setTransmitter(String transmitter) {
		this.transmitter = transmitter;
	}

	public String getRadioMhz() {
		return radioMhz;
	}

	public void setRadioMhz(String radioMhz) {
		this.radioMhz = radioMhz;
	}

	public String getFMMhz() {
		return FMMhz;
	}

	public void setFMMhz(String FMMhz) {
		this.FMMhz = FMMhz;
	}

	public String getRnaGMhz() {
		return rnaGMhz;
	}

	public void setRnaGMhz(String rnaGMhz) {
		this.rnaGMhz = rnaGMhz;
	}

	public String getLyricFmMhz() {
		return lyricFmMhz;
	}

	public void setLyricFmMhz(String lyricFmMhz) {
		this.lyricFmMhz = lyricFmMhz;
	}

	public String getERPKw() {
		return eRPKw;
	}

	public void setERPKw(String eRPKw) {
		this.eRPKw = eRPKw;
	}

	public ArrayList<CityChannelRadioEntity> getCityChannelRadioList() {
		return cityChannelRadioList;
	}

	public void setCityChannelRadioList(ArrayList<CityChannelRadioEntity> cityChannelRadioList) {
		this.cityChannelRadioList = cityChannelRadioList;
	}

	@Override
	public String toString() {
		return "RadioEntity{" +
			(radioId != 0 ? "radioId=" + radioId + "," : "") +
			(transmitter != null ? " transmitter=" + transmitter + "," : "") +
			(radioMhz != null ? " radioMhz=" + radioMhz + "," : "") +
			(FMMhz != null ? " FMMhz=" + FMMhz + "," : "") +
			(rnaGMhz != null ? " rnaGMhz=" + rnaGMhz + "," : "") +
			(lyricFmMhz != null ? " lyricFmMhz=" + lyricFmMhz + "," : "") +
			(eRPKw != null ? " eRPKw=" + eRPKw + "," : "") +
			(cityChannelRadioList != null ? " cityChannelRadioList=" + cityChannelRadioList + "," : "") +
			"}";
	}

}