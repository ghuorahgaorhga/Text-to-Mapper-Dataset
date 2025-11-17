package com.singcontest.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ParticipantsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private Double popularity;

	private ArrayList<PerformanceScoreEntity> performanceScoreList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getPopularity() {
		return popularity;
	}

	public void setPopularity(Double popularity) {
		this.popularity = popularity;
	}

	public ArrayList<PerformanceScoreEntity> getPerformanceScoreList() {
		return performanceScoreList;
	}

	public void setPerformanceScoreList(ArrayList<PerformanceScoreEntity> performanceScoreList) {
		this.performanceScoreList = performanceScoreList;
	}

	@Override
	public String toString() {
		return "ParticipantsEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(popularity != null ? " popularity=" + popularity + "," : "") +
			(performanceScoreList != null ? " performanceScoreList=" + performanceScoreList + "," : "") +
			"}";
	}

}