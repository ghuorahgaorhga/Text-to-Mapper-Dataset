package com.soccer3.entity;

import java.io.Serializable;

public class ClubEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int clubId;

	private String name;

	private String manager;

	private String captain;

	private String manufacturer;

	private String sponsor;

	private PlayerEntity playerEntity;

	public int getClubId() {
		return clubId;
	}

	public void setClubId(int clubId) {
		this.clubId = clubId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getManager() {
		return manager;
	}

	public void setManager(String manager) {
		this.manager = manager;
	}

	public String getCaptain() {
		return captain;
	}

	public void setCaptain(String captain) {
		this.captain = captain;
	}

	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	public String getSponsor() {
		return sponsor;
	}

	public void setSponsor(String sponsor) {
		this.sponsor = sponsor;
	}

	public PlayerEntity getPlayerEntity() {
		return playerEntity;
	}

	public void setPlayerEntity(PlayerEntity playerEntity) {
		this.playerEntity = playerEntity;
	}

	@Override
	public String toString() {
		return "ClubEntity{" +
			(clubId != 0 ? "clubId=" + clubId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(manager != null ? " manager=" + manager + "," : "") +
			(captain != null ? " captain=" + captain + "," : "") +
			(manufacturer != null ? " manufacturer=" + manufacturer + "," : "") +
			(sponsor != null ? " sponsor=" + sponsor + "," : "") +
			(playerEntity != null ? " playerEntity=" + playerEntity + "," : "") +
			"}";
	}

}