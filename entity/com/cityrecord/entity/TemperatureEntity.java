package com.cityrecord.entity;

import java.io.Serializable;

public class TemperatureEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int cityId;

	private Double jan;

	private Double feb;

	private Double mar;

	private Double apr;

	private Double jun;

	private Double jul;

	private Double aug;

	private Double sep;

	private Double oct;

	private Double nov;

	private Double dec;

	private CityEntity cityEntity;

	public int getCityId() {
		return cityId;
	}

	public void setCityId(int cityId) {
		this.cityId = cityId;
	}

	public Double getJan() {
		return jan;
	}

	public void setJan(Double jan) {
		this.jan = jan;
	}

	public Double getFeb() {
		return feb;
	}

	public void setFeb(Double feb) {
		this.feb = feb;
	}

	public Double getMar() {
		return mar;
	}

	public void setMar(Double mar) {
		this.mar = mar;
	}

	public Double getApr() {
		return apr;
	}

	public void setApr(Double apr) {
		this.apr = apr;
	}

	public Double getJun() {
		return jun;
	}

	public void setJun(Double jun) {
		this.jun = jun;
	}

	public Double getJul() {
		return jul;
	}

	public void setJul(Double jul) {
		this.jul = jul;
	}

	public Double getAug() {
		return aug;
	}

	public void setAug(Double aug) {
		this.aug = aug;
	}

	public Double getSep() {
		return sep;
	}

	public void setSep(Double sep) {
		this.sep = sep;
	}

	public Double getOct() {
		return oct;
	}

	public void setOct(Double oct) {
		this.oct = oct;
	}

	public Double getNov() {
		return nov;
	}

	public void setNov(Double nov) {
		this.nov = nov;
	}

	public Double getDec() {
		return dec;
	}

	public void setDec(Double dec) {
		this.dec = dec;
	}

	public CityEntity getCityEntity() {
		return cityEntity;
	}

	public void setCityEntity(CityEntity cityEntity) {
		this.cityEntity = cityEntity;
	}

	@Override
	public String toString() {
		return "TemperatureEntity{" +
			(cityId != 0 ? "cityId=" + cityId + "," : "") +
			(jan != null ? " jan=" + jan + "," : "") +
			(feb != null ? " feb=" + feb + "," : "") +
			(mar != null ? " mar=" + mar + "," : "") +
			(apr != null ? " apr=" + apr + "," : "") +
			(jun != null ? " jun=" + jun + "," : "") +
			(jul != null ? " jul=" + jul + "," : "") +
			(aug != null ? " aug=" + aug + "," : "") +
			(sep != null ? " sep=" + sep + "," : "") +
			(oct != null ? " oct=" + oct + "," : "") +
			(nov != null ? " nov=" + nov + "," : "") +
			(dec != null ? " dec=" + dec + "," : "") +
			(cityEntity != null ? " cityEntity=" + cityEntity + "," : "") +
			"}";
	}

}