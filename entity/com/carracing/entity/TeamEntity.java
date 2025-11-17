package com.carracing.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TeamEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int teamId;

	private String team;

	private String make;

	private String manager;

	private String sponsor;

	private String carOwner;

	private ArrayList<DriverEntity> driverList;

	public int getTeamId() {
		return teamId;
	}

	public void setTeamId(int teamId) {
		this.teamId = teamId;
	}

	public String getTeam() {
		return team;
	}

	public void setTeam(String team) {
		this.team = team;
	}

	public String getMake() {
		return make;
	}

	public void setMake(String make) {
		this.make = make;
	}

	public String getManager() {
		return manager;
	}

	public void setManager(String manager) {
		this.manager = manager;
	}

	public String getSponsor() {
		return sponsor;
	}

	public void setSponsor(String sponsor) {
		this.sponsor = sponsor;
	}

	public String getCarOwner() {
		return carOwner;
	}

	public void setCarOwner(String carOwner) {
		this.carOwner = carOwner;
	}

	public ArrayList<DriverEntity> getDriverList() {
		return driverList;
	}

	public void setDriverList(ArrayList<DriverEntity> driverList) {
		this.driverList = driverList;
	}

	@Override
	public String toString() {
		return "TeamEntity{" +
			(teamId != 0 ? "teamId=" + teamId + "," : "") +
			(team != null ? " team=" + team + "," : "") +
			(make != null ? " make=" + make + "," : "") +
			(manager != null ? " manager=" + manager + "," : "") +
			(sponsor != null ? " sponsor=" + sponsor + "," : "") +
			(carOwner != null ? " carOwner=" + carOwner + "," : "") +
			(driverList != null ? " driverList=" + driverList + "," : "") +
			"}";
	}

}