package com.soccer1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PlayerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private int playerApiId;

	private String playerName;

	private int playerFifaApiId;

	private String birthday;

	private int height;

	private int weight;

	private ArrayList<PlayerAttributesEntity> playerAttributesList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getPlayerApiId() {
		return playerApiId;
	}

	public void setPlayerApiId(int playerApiId) {
		this.playerApiId = playerApiId;
	}

	public String getPlayerName() {
		return playerName;
	}

	public void setPlayerName(String playerName) {
		this.playerName = playerName;
	}

	public int getPlayerFifaApiId() {
		return playerFifaApiId;
	}

	public void setPlayerFifaApiId(int playerFifaApiId) {
		this.playerFifaApiId = playerFifaApiId;
	}

	public String getBirthday() {
		return birthday;
	}

	public void setBirthday(String birthday) {
		this.birthday = birthday;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	public int getWeight() {
		return weight;
	}

	public void setWeight(int weight) {
		this.weight = weight;
	}

	public ArrayList<PlayerAttributesEntity> getPlayerAttributesList() {
		return playerAttributesList;
	}

	public void setPlayerAttributesList(ArrayList<PlayerAttributesEntity> playerAttributesList) {
		this.playerAttributesList = playerAttributesList;
	}

	@Override
	public String toString() {
		return "PlayerEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(playerApiId != 0 ? "playerApiId=" + playerApiId + "," : "") +
			(playerName != null ? " playerName=" + playerName + "," : "") +
			(playerFifaApiId != 0 ? "playerFifaApiId=" + playerFifaApiId + "," : "") +
			(birthday != null ? " birthday=" + birthday + "," : "") +
			(height != 0 ? "height=" + height + "," : "") +
			(weight != 0 ? "weight=" + weight + "," : "") +
			(playerAttributesList != null ? " playerAttributesList=" + playerAttributesList + "," : "") +
			"}";
	}

}