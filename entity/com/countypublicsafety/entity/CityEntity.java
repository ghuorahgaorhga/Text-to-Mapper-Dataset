package com.countypublicsafety.entity;

import java.io.Serializable;

public class CityEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int cityId;

	private int countyId;

	private String name;

	private Double white;

	private Double black;

	private Double amerindian;

	private Double asian;

	private Double multiracial;

	private Double hispanic;

	private CountyPublicSafetyEntity countyPublicSafetyEntity;

	public int getCityId() {
		return cityId;
	}

	public void setCityId(int cityId) {
		this.cityId = cityId;
	}

	public int getCountyId() {
		return countyId;
	}

	public void setCountyId(int countyId) {
		this.countyId = countyId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getWhite() {
		return white;
	}

	public void setWhite(Double white) {
		this.white = white;
	}

	public Double getBlack() {
		return black;
	}

	public void setBlack(Double black) {
		this.black = black;
	}

	public Double getAmerindian() {
		return amerindian;
	}

	public void setAmerindian(Double amerindian) {
		this.amerindian = amerindian;
	}

	public Double getAsian() {
		return asian;
	}

	public void setAsian(Double asian) {
		this.asian = asian;
	}

	public Double getMultiracial() {
		return multiracial;
	}

	public void setMultiracial(Double multiracial) {
		this.multiracial = multiracial;
	}

	public Double getHispanic() {
		return hispanic;
	}

	public void setHispanic(Double hispanic) {
		this.hispanic = hispanic;
	}

	public CountyPublicSafetyEntity getCountyPublicSafetyEntity() {
		return countyPublicSafetyEntity;
	}

	public void setCountyPublicSafetyEntity(CountyPublicSafetyEntity countyPublicSafetyEntity) {
		this.countyPublicSafetyEntity = countyPublicSafetyEntity;
	}

	@Override
	public String toString() {
		return "CityEntity{" +
			(cityId != 0 ? "cityId=" + cityId + "," : "") +
			(countyId != 0 ? "countyId=" + countyId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(white != null ? " white=" + white + "," : "") +
			(black != null ? " black=" + black + "," : "") +
			(amerindian != null ? " amerindian=" + amerindian + "," : "") +
			(asian != null ? " asian=" + asian + "," : "") +
			(multiracial != null ? " multiracial=" + multiracial + "," : "") +
			(hispanic != null ? " hispanic=" + hispanic + "," : "") +
			(countyPublicSafetyEntity != null ? " countyPublicSafetyEntity=" + countyPublicSafetyEntity + "," : "") +
			"}";
	}

}