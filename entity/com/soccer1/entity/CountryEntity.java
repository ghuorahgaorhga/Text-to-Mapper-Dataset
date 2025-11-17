package com.soccer1.entity;

import java.io.Serializable;

public class CountryEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private LeagueEntity leagueEntity;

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

	public LeagueEntity getLeagueEntity() {
		return leagueEntity;
	}

	public void setLeagueEntity(LeagueEntity leagueEntity) {
		this.leagueEntity = leagueEntity;
	}

	@Override
	public String toString() {
		return "CountryEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(leagueEntity != null ? " leagueEntity=" + leagueEntity + "," : "") +
			"}";
	}

}