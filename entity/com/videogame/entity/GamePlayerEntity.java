package com.videogame.entity;

import java.io.Serializable;

public class GamePlayerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int playerId;

	private int gameId;

	private boolean ifActive;

	private GameEntity gameEntity;

	private PlayerEntity playerEntity;

	public int getPlayerId() {
		return playerId;
	}

	public void setPlayerId(int playerId) {
		this.playerId = playerId;
	}

	public int getGameId() {
		return gameId;
	}

	public void setGameId(int gameId) {
		this.gameId = gameId;
	}

	public boolean getIfActive() {
		return ifActive;
	}

	public void setIfActive(boolean ifActive) {
		this.ifActive = ifActive;
	}

	public GameEntity getGameEntity() {
		return gameEntity;
	}

	public void setGameEntity(GameEntity gameEntity) {
		this.gameEntity = gameEntity;
	}

	public PlayerEntity getPlayerEntity() {
		return playerEntity;
	}

	public void setPlayerEntity(PlayerEntity playerEntity) {
		this.playerEntity = playerEntity;
	}

	@Override
	public String toString() {
		return "GamePlayerEntity{" +
			(playerId != 0 ? "playerId=" + playerId + "," : "") +
			(gameId != 0 ? "gameId=" + gameId + "," : "") +
			(ifActive != false ? "ifActive=" + ifActive + "," : "") +
			(gameEntity != null ? " gameEntity=" + gameEntity + "," : "") +
			(playerEntity != null ? " playerEntity=" + playerEntity + "," : "") +
			"}";
	}

}