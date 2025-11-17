package com.stormrecord.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StormEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stormId;

	private String name;

	private String datesActive;

	private int maxSpeed;

	private Double damageMillionsUsd;

	private int numberDeaths;

	private ArrayList<AffectedRegionEntity> affectedRegionList;

	public int getStormId() {
		return stormId;
	}

	public void setStormId(int stormId) {
		this.stormId = stormId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDatesActive() {
		return datesActive;
	}

	public void setDatesActive(String datesActive) {
		this.datesActive = datesActive;
	}

	public int getMaxSpeed() {
		return maxSpeed;
	}

	public void setMaxSpeed(int maxSpeed) {
		this.maxSpeed = maxSpeed;
	}

	public Double getDamageMillionsUsd() {
		return damageMillionsUsd;
	}

	public void setDamageMillionsUsd(Double damageMillionsUsd) {
		this.damageMillionsUsd = damageMillionsUsd;
	}

	public int getNumberDeaths() {
		return numberDeaths;
	}

	public void setNumberDeaths(int numberDeaths) {
		this.numberDeaths = numberDeaths;
	}

	public ArrayList<AffectedRegionEntity> getAffectedRegionList() {
		return affectedRegionList;
	}

	public void setAffectedRegionList(ArrayList<AffectedRegionEntity> affectedRegionList) {
		this.affectedRegionList = affectedRegionList;
	}

	@Override
	public String toString() {
		return "StormEntity{" +
			(stormId != 0 ? "stormId=" + stormId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(datesActive != null ? " datesActive=" + datesActive + "," : "") +
			(maxSpeed != 0 ? "maxSpeed=" + maxSpeed + "," : "") +
			(damageMillionsUsd != null ? " damageMillionsUsd=" + damageMillionsUsd + "," : "") +
			(numberDeaths != 0 ? "numberDeaths=" + numberDeaths + "," : "") +
			(affectedRegionList != null ? " affectedRegionList=" + affectedRegionList + "," : "") +
			"}";
	}

}