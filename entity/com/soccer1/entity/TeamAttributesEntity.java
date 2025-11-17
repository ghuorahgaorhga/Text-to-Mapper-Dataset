package com.soccer1.entity;

import java.io.Serializable;

public class TeamAttributesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private int teamFifaApiId;

	private int teamApiId;

	private String date;

	private int buildUpPlaySpeed;

	private String buildUpPlaySpeedClass;

	private int buildUpPlayDribbling;

	private String buildUpPlayDribblingClass;

	private int buildUpPlayPassing;

	private String buildUpPlayPassingClass;

	private String buildUpPlayPositioningClass;

	private int chanceCreationPassing;

	private String chanceCreationPassingClass;

	private int chanceCreationCrossing;

	private String chanceCreationCrossingClass;

	private int chanceCreationShooting;

	private String chanceCreationShootingClass;

	private String chanceCreationPositioningClass;

	private int defencePressure;

	private String defencePressureClass;

	private int defenceAggression;

	private String defenceAggressionClass;

	private int defenceTeamWidth;

	private String defenceTeamWidthClass;

	private String defenceDefenderLineClass;

	private TeamEntity teamEntity;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getTeamFifaApiId() {
		return teamFifaApiId;
	}

	public void setTeamFifaApiId(int teamFifaApiId) {
		this.teamFifaApiId = teamFifaApiId;
	}

	public int getTeamApiId() {
		return teamApiId;
	}

	public void setTeamApiId(int teamApiId) {
		this.teamApiId = teamApiId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public int getBuildUpPlaySpeed() {
		return buildUpPlaySpeed;
	}

	public void setBuildUpPlaySpeed(int buildUpPlaySpeed) {
		this.buildUpPlaySpeed = buildUpPlaySpeed;
	}

	public String getBuildUpPlaySpeedClass() {
		return buildUpPlaySpeedClass;
	}

	public void setBuildUpPlaySpeedClass(String buildUpPlaySpeedClass) {
		this.buildUpPlaySpeedClass = buildUpPlaySpeedClass;
	}

	public int getBuildUpPlayDribbling() {
		return buildUpPlayDribbling;
	}

	public void setBuildUpPlayDribbling(int buildUpPlayDribbling) {
		this.buildUpPlayDribbling = buildUpPlayDribbling;
	}

	public String getBuildUpPlayDribblingClass() {
		return buildUpPlayDribblingClass;
	}

	public void setBuildUpPlayDribblingClass(String buildUpPlayDribblingClass) {
		this.buildUpPlayDribblingClass = buildUpPlayDribblingClass;
	}

	public int getBuildUpPlayPassing() {
		return buildUpPlayPassing;
	}

	public void setBuildUpPlayPassing(int buildUpPlayPassing) {
		this.buildUpPlayPassing = buildUpPlayPassing;
	}

	public String getBuildUpPlayPassingClass() {
		return buildUpPlayPassingClass;
	}

	public void setBuildUpPlayPassingClass(String buildUpPlayPassingClass) {
		this.buildUpPlayPassingClass = buildUpPlayPassingClass;
	}

	public String getBuildUpPlayPositioningClass() {
		return buildUpPlayPositioningClass;
	}

	public void setBuildUpPlayPositioningClass(String buildUpPlayPositioningClass) {
		this.buildUpPlayPositioningClass = buildUpPlayPositioningClass;
	}

	public int getChanceCreationPassing() {
		return chanceCreationPassing;
	}

	public void setChanceCreationPassing(int chanceCreationPassing) {
		this.chanceCreationPassing = chanceCreationPassing;
	}

	public String getChanceCreationPassingClass() {
		return chanceCreationPassingClass;
	}

	public void setChanceCreationPassingClass(String chanceCreationPassingClass) {
		this.chanceCreationPassingClass = chanceCreationPassingClass;
	}

	public int getChanceCreationCrossing() {
		return chanceCreationCrossing;
	}

	public void setChanceCreationCrossing(int chanceCreationCrossing) {
		this.chanceCreationCrossing = chanceCreationCrossing;
	}

	public String getChanceCreationCrossingClass() {
		return chanceCreationCrossingClass;
	}

	public void setChanceCreationCrossingClass(String chanceCreationCrossingClass) {
		this.chanceCreationCrossingClass = chanceCreationCrossingClass;
	}

	public int getChanceCreationShooting() {
		return chanceCreationShooting;
	}

	public void setChanceCreationShooting(int chanceCreationShooting) {
		this.chanceCreationShooting = chanceCreationShooting;
	}

	public String getChanceCreationShootingClass() {
		return chanceCreationShootingClass;
	}

	public void setChanceCreationShootingClass(String chanceCreationShootingClass) {
		this.chanceCreationShootingClass = chanceCreationShootingClass;
	}

	public String getChanceCreationPositioningClass() {
		return chanceCreationPositioningClass;
	}

	public void setChanceCreationPositioningClass(String chanceCreationPositioningClass) {
		this.chanceCreationPositioningClass = chanceCreationPositioningClass;
	}

	public int getDefencePressure() {
		return defencePressure;
	}

	public void setDefencePressure(int defencePressure) {
		this.defencePressure = defencePressure;
	}

	public String getDefencePressureClass() {
		return defencePressureClass;
	}

	public void setDefencePressureClass(String defencePressureClass) {
		this.defencePressureClass = defencePressureClass;
	}

	public int getDefenceAggression() {
		return defenceAggression;
	}

	public void setDefenceAggression(int defenceAggression) {
		this.defenceAggression = defenceAggression;
	}

	public String getDefenceAggressionClass() {
		return defenceAggressionClass;
	}

	public void setDefenceAggressionClass(String defenceAggressionClass) {
		this.defenceAggressionClass = defenceAggressionClass;
	}

	public int getDefenceTeamWidth() {
		return defenceTeamWidth;
	}

	public void setDefenceTeamWidth(int defenceTeamWidth) {
		this.defenceTeamWidth = defenceTeamWidth;
	}

	public String getDefenceTeamWidthClass() {
		return defenceTeamWidthClass;
	}

	public void setDefenceTeamWidthClass(String defenceTeamWidthClass) {
		this.defenceTeamWidthClass = defenceTeamWidthClass;
	}

	public String getDefenceDefenderLineClass() {
		return defenceDefenderLineClass;
	}

	public void setDefenceDefenderLineClass(String defenceDefenderLineClass) {
		this.defenceDefenderLineClass = defenceDefenderLineClass;
	}

	public TeamEntity getTeamEntity() {
		return teamEntity;
	}

	public void setTeamEntity(TeamEntity teamEntity) {
		this.teamEntity = teamEntity;
	}

	@Override
	public String toString() {
		return "TeamAttributesEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(teamFifaApiId != 0 ? "teamFifaApiId=" + teamFifaApiId + "," : "") +
			(teamApiId != 0 ? "teamApiId=" + teamApiId + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(buildUpPlaySpeed != 0 ? "buildUpPlaySpeed=" + buildUpPlaySpeed + "," : "") +
			(buildUpPlaySpeedClass != null ? " buildUpPlaySpeedClass=" + buildUpPlaySpeedClass + "," : "") +
			(buildUpPlayDribbling != 0 ? "buildUpPlayDribbling=" + buildUpPlayDribbling + "," : "") +
			(buildUpPlayDribblingClass != null ? " buildUpPlayDribblingClass=" + buildUpPlayDribblingClass + "," : "") +
			(buildUpPlayPassing != 0 ? "buildUpPlayPassing=" + buildUpPlayPassing + "," : "") +
			(buildUpPlayPassingClass != null ? " buildUpPlayPassingClass=" + buildUpPlayPassingClass + "," : "") +
			(buildUpPlayPositioningClass != null ? " buildUpPlayPositioningClass=" + buildUpPlayPositioningClass + "," : "") +
			(chanceCreationPassing != 0 ? "chanceCreationPassing=" + chanceCreationPassing + "," : "") +
			(chanceCreationPassingClass != null ? " chanceCreationPassingClass=" + chanceCreationPassingClass + "," : "") +
			(chanceCreationCrossing != 0 ? "chanceCreationCrossing=" + chanceCreationCrossing + "," : "") +
			(chanceCreationCrossingClass != null ? " chanceCreationCrossingClass=" + chanceCreationCrossingClass + "," : "") +
			(chanceCreationShooting != 0 ? "chanceCreationShooting=" + chanceCreationShooting + "," : "") +
			(chanceCreationShootingClass != null ? " chanceCreationShootingClass=" + chanceCreationShootingClass + "," : "") +
			(chanceCreationPositioningClass != null ? " chanceCreationPositioningClass=" + chanceCreationPositioningClass + "," : "") +
			(defencePressure != 0 ? "defencePressure=" + defencePressure + "," : "") +
			(defencePressureClass != null ? " defencePressureClass=" + defencePressureClass + "," : "") +
			(defenceAggression != 0 ? "defenceAggression=" + defenceAggression + "," : "") +
			(defenceAggressionClass != null ? " defenceAggressionClass=" + defenceAggressionClass + "," : "") +
			(defenceTeamWidth != 0 ? "defenceTeamWidth=" + defenceTeamWidth + "," : "") +
			(defenceTeamWidthClass != null ? " defenceTeamWidthClass=" + defenceTeamWidthClass + "," : "") +
			(defenceDefenderLineClass != null ? " defenceDefenderLineClass=" + defenceDefenderLineClass + "," : "") +
			(teamEntity != null ? " teamEntity=" + teamEntity + "," : "") +
			"}";
	}

}