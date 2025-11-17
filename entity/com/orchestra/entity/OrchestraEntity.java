package com.orchestra.entity;

import java.io.Serializable;

public class OrchestraEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int orchestraId;

	private String orchestra;

	private int conductorId;

	private String recordCompany;

	private Double yearOfFounded;

	private String majorRecordFormat;

	private ConductorEntity conductorEntity;

	private PerformanceEntity performanceEntity;

	public int getOrchestraId() {
		return orchestraId;
	}

	public void setOrchestraId(int orchestraId) {
		this.orchestraId = orchestraId;
	}

	public String getOrchestra() {
		return orchestra;
	}

	public void setOrchestra(String orchestra) {
		this.orchestra = orchestra;
	}

	public int getConductorId() {
		return conductorId;
	}

	public void setConductorId(int conductorId) {
		this.conductorId = conductorId;
	}

	public String getRecordCompany() {
		return recordCompany;
	}

	public void setRecordCompany(String recordCompany) {
		this.recordCompany = recordCompany;
	}

	public Double getYearOfFounded() {
		return yearOfFounded;
	}

	public void setYearOfFounded(Double yearOfFounded) {
		this.yearOfFounded = yearOfFounded;
	}

	public String getMajorRecordFormat() {
		return majorRecordFormat;
	}

	public void setMajorRecordFormat(String majorRecordFormat) {
		this.majorRecordFormat = majorRecordFormat;
	}

	public ConductorEntity getConductorEntity() {
		return conductorEntity;
	}

	public void setConductorEntity(ConductorEntity conductorEntity) {
		this.conductorEntity = conductorEntity;
	}

	public PerformanceEntity getPerformanceEntity() {
		return performanceEntity;
	}

	public void setPerformanceEntity(PerformanceEntity performanceEntity) {
		this.performanceEntity = performanceEntity;
	}

	@Override
	public String toString() {
		return "OrchestraEntity{" +
			(orchestraId != 0 ? "orchestraId=" + orchestraId + "," : "") +
			(orchestra != null ? " orchestra=" + orchestra + "," : "") +
			(conductorId != 0 ? "conductorId=" + conductorId + "," : "") +
			(recordCompany != null ? " recordCompany=" + recordCompany + "," : "") +
			(yearOfFounded != null ? " yearOfFounded=" + yearOfFounded + "," : "") +
			(majorRecordFormat != null ? " majorRecordFormat=" + majorRecordFormat + "," : "") +
			(conductorEntity != null ? " conductorEntity=" + conductorEntity + "," : "") +
			(performanceEntity != null ? " performanceEntity=" + performanceEntity + "," : "") +
			"}";
	}

}