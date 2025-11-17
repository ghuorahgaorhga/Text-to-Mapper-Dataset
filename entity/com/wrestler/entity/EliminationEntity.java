package com.wrestler.entity;

import java.io.Serializable;

public class EliminationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String eliminationId;

	private String wrestlerId;

	private String team;

	private String eliminatedBy;

	private String eliminationMove;

	private String time;

	private WrestlerEntity wrestlerEntity;

	public String getEliminationId() {
		return eliminationId;
	}

	public void setEliminationId(String eliminationId) {
		this.eliminationId = eliminationId;
	}

	public String getWrestlerId() {
		return wrestlerId;
	}

	public void setWrestlerId(String wrestlerId) {
		this.wrestlerId = wrestlerId;
	}

	public String getTeam() {
		return team;
	}

	public void setTeam(String team) {
		this.team = team;
	}

	public String getEliminatedBy() {
		return eliminatedBy;
	}

	public void setEliminatedBy(String eliminatedBy) {
		this.eliminatedBy = eliminatedBy;
	}

	public String getEliminationMove() {
		return eliminationMove;
	}

	public void setEliminationMove(String eliminationMove) {
		this.eliminationMove = eliminationMove;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public WrestlerEntity getWrestlerEntity() {
		return wrestlerEntity;
	}

	public void setWrestlerEntity(WrestlerEntity wrestlerEntity) {
		this.wrestlerEntity = wrestlerEntity;
	}

	@Override
	public String toString() {
		return "EliminationEntity{" +
			(eliminationId != null ? " eliminationId=" + eliminationId + "," : "") +
			(wrestlerId != null ? " wrestlerId=" + wrestlerId + "," : "") +
			(team != null ? " team=" + team + "," : "") +
			(eliminatedBy != null ? " eliminatedBy=" + eliminatedBy + "," : "") +
			(eliminationMove != null ? " eliminationMove=" + eliminationMove + "," : "") +
			(time != null ? " time=" + time + "," : "") +
			(wrestlerEntity != null ? " wrestlerEntity=" + wrestlerEntity + "," : "") +
			"}";
	}

}