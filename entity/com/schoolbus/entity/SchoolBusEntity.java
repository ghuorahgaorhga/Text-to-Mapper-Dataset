package com.schoolbus.entity;

import java.io.Serializable;

public class SchoolBusEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int schoolId;

	private int driverId;

	private int yearsWorking;

	private boolean ifFullTime;

	private DriverEntity driverEntity;

	private SchoolEntity schoolEntity;

	public int getSchoolId() {
		return schoolId;
	}

	public void setSchoolId(int schoolId) {
		this.schoolId = schoolId;
	}

	public int getDriverId() {
		return driverId;
	}

	public void setDriverId(int driverId) {
		this.driverId = driverId;
	}

	public int getYearsWorking() {
		return yearsWorking;
	}

	public void setYearsWorking(int yearsWorking) {
		this.yearsWorking = yearsWorking;
	}

	public boolean getIfFullTime() {
		return ifFullTime;
	}

	public void setIfFullTime(boolean ifFullTime) {
		this.ifFullTime = ifFullTime;
	}

	public DriverEntity getDriverEntity() {
		return driverEntity;
	}

	public void setDriverEntity(DriverEntity driverEntity) {
		this.driverEntity = driverEntity;
	}

	public SchoolEntity getSchoolEntity() {
		return schoolEntity;
	}

	public void setSchoolEntity(SchoolEntity schoolEntity) {
		this.schoolEntity = schoolEntity;
	}

	@Override
	public String toString() {
		return "SchoolBusEntity{" +
			(schoolId != 0 ? "schoolId=" + schoolId + "," : "") +
			(driverId != 0 ? "driverId=" + driverId + "," : "") +
			(yearsWorking != 0 ? "yearsWorking=" + yearsWorking + "," : "") +
			(ifFullTime != false ? "ifFullTime=" + ifFullTime + "," : "") +
			(driverEntity != null ? " driverEntity=" + driverEntity + "," : "") +
			(schoolEntity != null ? " schoolEntity=" + schoolEntity + "," : "") +
			"}";
	}

}