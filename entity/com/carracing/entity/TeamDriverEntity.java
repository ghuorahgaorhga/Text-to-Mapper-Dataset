package com.carracing.entity;

import java.io.Serializable;

public class TeamDriverEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int teamId;

	private int driverId;

	public int getTeamId() {
		return teamId;
	}

	public void setTeamId(int teamId) {
		this.teamId = teamId;
	}

	public int getDriverId() {
		return driverId;
	}

	public void setDriverId(int driverId) {
		this.driverId = driverId;
	}

	@Override
	public String toString() {
		return "TeamDriverEntity{" +
			(teamId != 0 ? "teamId=" + teamId + "," : "") +
			(driverId != 0 ? "driverId=" + driverId + "," : "") +
			"}";
	}

}