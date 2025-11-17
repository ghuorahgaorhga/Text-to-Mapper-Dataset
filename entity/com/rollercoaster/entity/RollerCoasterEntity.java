package com.rollercoaster.entity;

import java.io.Serializable;

public class RollerCoasterEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int rollerCoasterId;

	private String name;

	private String park;

	private int countryId;

	private Double length;

	private Double height;

	private String speed;

	private String opened;

	private String status;

	private CountryEntity countryEntity;

	public int getRollerCoasterId() {
		return rollerCoasterId;
	}

	public void setRollerCoasterId(int rollerCoasterId) {
		this.rollerCoasterId = rollerCoasterId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPark() {
		return park;
	}

	public void setPark(String park) {
		this.park = park;
	}

	public int getCountryId() {
		return countryId;
	}

	public void setCountryId(int countryId) {
		this.countryId = countryId;
	}

	public Double getLength() {
		return length;
	}

	public void setLength(Double length) {
		this.length = length;
	}

	public Double getHeight() {
		return height;
	}

	public void setHeight(Double height) {
		this.height = height;
	}

	public String getSpeed() {
		return speed;
	}

	public void setSpeed(String speed) {
		this.speed = speed;
	}

	public String getOpened() {
		return opened;
	}

	public void setOpened(String opened) {
		this.opened = opened;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public CountryEntity getCountryEntity() {
		return countryEntity;
	}

	public void setCountryEntity(CountryEntity countryEntity) {
		this.countryEntity = countryEntity;
	}

	@Override
	public String toString() {
		return "RollerCoasterEntity{" +
			(rollerCoasterId != 0 ? "rollerCoasterId=" + rollerCoasterId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(park != null ? " park=" + park + "," : "") +
			(countryId != 0 ? "countryId=" + countryId + "," : "") +
			(length != null ? " length=" + length + "," : "") +
			(height != null ? " height=" + height + "," : "") +
			(speed != null ? " speed=" + speed + "," : "") +
			(opened != null ? " opened=" + opened + "," : "") +
			(status != null ? " status=" + status + "," : "") +
			(countryEntity != null ? " countryEntity=" + countryEntity + "," : "") +
			"}";
	}

}