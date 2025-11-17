package com.gameinjury.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StadiumEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private int homeGames;

	private Double averageAttendance;

	private Double totalAttendance;

	private Double capacityPercentage;

	private ArrayList<GameEntity> gameList;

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

	public int getHomeGames() {
		return homeGames;
	}

	public void setHomeGames(int homeGames) {
		this.homeGames = homeGames;
	}

	public Double getAverageAttendance() {
		return averageAttendance;
	}

	public void setAverageAttendance(Double averageAttendance) {
		this.averageAttendance = averageAttendance;
	}

	public Double getTotalAttendance() {
		return totalAttendance;
	}

	public void setTotalAttendance(Double totalAttendance) {
		this.totalAttendance = totalAttendance;
	}

	public Double getCapacityPercentage() {
		return capacityPercentage;
	}

	public void setCapacityPercentage(Double capacityPercentage) {
		this.capacityPercentage = capacityPercentage;
	}

	public ArrayList<GameEntity> getGameList() {
		return gameList;
	}

	public void setGameList(ArrayList<GameEntity> gameList) {
		this.gameList = gameList;
	}

	@Override
	public String toString() {
		return "StadiumEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(homeGames != 0 ? "homeGames=" + homeGames + "," : "") +
			(averageAttendance != null ? " averageAttendance=" + averageAttendance + "," : "") +
			(totalAttendance != null ? " totalAttendance=" + totalAttendance + "," : "") +
			(capacityPercentage != null ? " capacityPercentage=" + capacityPercentage + "," : "") +
			(gameList != null ? " gameList=" + gameList + "," : "") +
			"}";
	}

}