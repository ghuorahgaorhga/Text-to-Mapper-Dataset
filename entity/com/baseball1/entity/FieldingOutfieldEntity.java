package com.baseball1.entity;

import java.io.Serializable;

public class FieldingOutfieldEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String playerId;

	private int year;

	private int stint;

	private Double glf;

	private Double gcf;

	private Double grf;

	private PlayerEntity playerEntity;

	public String getPlayerId() {
		return playerId;
	}

	public void setPlayerId(String playerId) {
		this.playerId = playerId;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public int getStint() {
		return stint;
	}

	public void setStint(int stint) {
		this.stint = stint;
	}

	public Double getGlf() {
		return glf;
	}

	public void setGlf(Double glf) {
		this.glf = glf;
	}

	public Double getGcf() {
		return gcf;
	}

	public void setGcf(Double gcf) {
		this.gcf = gcf;
	}

	public Double getGrf() {
		return grf;
	}

	public void setGrf(Double grf) {
		this.grf = grf;
	}

	public PlayerEntity getPlayerEntity() {
		return playerEntity;
	}

	public void setPlayerEntity(PlayerEntity playerEntity) {
		this.playerEntity = playerEntity;
	}

	@Override
	public String toString() {
		return "FieldingOutfieldEntity{" +
			(playerId != null ? " playerId=" + playerId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(stint != 0 ? "stint=" + stint + "," : "") +
			(glf != null ? " glf=" + glf + "," : "") +
			(gcf != null ? " gcf=" + gcf + "," : "") +
			(grf != null ? " grf=" + grf + "," : "") +
			(playerEntity != null ? " playerEntity=" + playerEntity + "," : "") +
			"}";
	}

}