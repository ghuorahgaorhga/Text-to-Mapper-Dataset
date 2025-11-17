package com.gameinjury.entity;

import java.io.Serializable;

public class InjuryAccidentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int gameId;

	private int id;

	private String player;

	private String injury;

	private String numberOfMatches;

	private String source;

	private GameEntity gameEntity;

	public int getGameId() {
		return gameId;
	}

	public void setGameId(int gameId) {
		this.gameId = gameId;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getPlayer() {
		return player;
	}

	public void setPlayer(String player) {
		this.player = player;
	}

	public String getInjury() {
		return injury;
	}

	public void setInjury(String injury) {
		this.injury = injury;
	}

	public String getNumberOfMatches() {
		return numberOfMatches;
	}

	public void setNumberOfMatches(String numberOfMatches) {
		this.numberOfMatches = numberOfMatches;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public GameEntity getGameEntity() {
		return gameEntity;
	}

	public void setGameEntity(GameEntity gameEntity) {
		this.gameEntity = gameEntity;
	}

	@Override
	public String toString() {
		return "InjuryAccidentEntity{" +
			(gameId != 0 ? "gameId=" + gameId + "," : "") +
			(id != 0 ? "id=" + id + "," : "") +
			(player != null ? " player=" + player + "," : "") +
			(injury != null ? " injury=" + injury + "," : "") +
			(numberOfMatches != null ? " numberOfMatches=" + numberOfMatches + "," : "") +
			(source != null ? " source=" + source + "," : "") +
			(gameEntity != null ? " gameEntity=" + gameEntity + "," : "") +
			"}";
	}

}