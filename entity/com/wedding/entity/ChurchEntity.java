package com.wedding.entity;

import java.io.Serializable;

public class ChurchEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int churchId;

	private String name;

	private String organizedBy;

	private int openDate;

	private String continuationOf;

	private WeddingEntity weddingEntity;

	public int getChurchId() {
		return churchId;
	}

	public void setChurchId(int churchId) {
		this.churchId = churchId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getOrganizedBy() {
		return organizedBy;
	}

	public void setOrganizedBy(String organizedBy) {
		this.organizedBy = organizedBy;
	}

	public int getOpenDate() {
		return openDate;
	}

	public void setOpenDate(int openDate) {
		this.openDate = openDate;
	}

	public String getContinuationOf() {
		return continuationOf;
	}

	public void setContinuationOf(String continuationOf) {
		this.continuationOf = continuationOf;
	}

	public WeddingEntity getWeddingEntity() {
		return weddingEntity;
	}

	public void setWeddingEntity(WeddingEntity weddingEntity) {
		this.weddingEntity = weddingEntity;
	}

	@Override
	public String toString() {
		return "ChurchEntity{" +
			(churchId != 0 ? "churchId=" + churchId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(organizedBy != null ? " organizedBy=" + organizedBy + "," : "") +
			(openDate != 0 ? "openDate=" + openDate + "," : "") +
			(continuationOf != null ? " continuationOf=" + continuationOf + "," : "") +
			(weddingEntity != null ? " weddingEntity=" + weddingEntity + "," : "") +
			"}";
	}

}