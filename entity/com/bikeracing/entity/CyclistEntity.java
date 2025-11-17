package com.bikeracing.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CyclistEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private int heat;

	private String name;

	private String nation;

	private Double result;

	private ArrayList<CyclistsOwnBikesEntity> cyclistsOwnBikesList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getHeat() {
		return heat;
	}

	public void setHeat(int heat) {
		this.heat = heat;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNation() {
		return nation;
	}

	public void setNation(String nation) {
		this.nation = nation;
	}

	public Double getResult() {
		return result;
	}

	public void setResult(Double result) {
		this.result = result;
	}

	public ArrayList<CyclistsOwnBikesEntity> getCyclistsOwnBikesList() {
		return cyclistsOwnBikesList;
	}

	public void setCyclistsOwnBikesList(ArrayList<CyclistsOwnBikesEntity> cyclistsOwnBikesList) {
		this.cyclistsOwnBikesList = cyclistsOwnBikesList;
	}

	@Override
	public String toString() {
		return "CyclistEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(heat != 0 ? "heat=" + heat + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(nation != null ? " nation=" + nation + "," : "") +
			(result != null ? " result=" + result + "," : "") +
			(cyclistsOwnBikesList != null ? " cyclistsOwnBikesList=" + cyclistsOwnBikesList + "," : "") +
			"}";
	}

}