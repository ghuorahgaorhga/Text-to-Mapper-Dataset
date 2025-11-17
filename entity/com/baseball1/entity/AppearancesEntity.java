package com.baseball1.entity;

import java.io.Serializable;

public class AppearancesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int year;

	private String teamId;

	private String leagueId;

	private String playerId;

	private Double gAll;

	private Double gs;

	private int gBatting;

	private Double gDefense;

	private int gP;

	private int gC;

	private int g1b;

	private int g2b;

	private int g3b;

	private int gSs;

	private int gLf;

	private int gCf;

	private int gRf;

	private int gOf;

	private Double gDh;

	private Double gPh;

	private Double gPr;

	private PlayerEntity playerEntity;

	private TeamEntity teamEntity;

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getTeamId() {
		return teamId;
	}

	public void setTeamId(String teamId) {
		this.teamId = teamId;
	}

	public String getLeagueId() {
		return leagueId;
	}

	public void setLeagueId(String leagueId) {
		this.leagueId = leagueId;
	}

	public String getPlayerId() {
		return playerId;
	}

	public void setPlayerId(String playerId) {
		this.playerId = playerId;
	}

	public Double getGAll() {
		return gAll;
	}

	public void setGAll(Double gAll) {
		this.gAll = gAll;
	}

	public Double getGs() {
		return gs;
	}

	public void setGs(Double gs) {
		this.gs = gs;
	}

	public int getGBatting() {
		return gBatting;
	}

	public void setGBatting(int gBatting) {
		this.gBatting = gBatting;
	}

	public Double getGDefense() {
		return gDefense;
	}

	public void setGDefense(Double gDefense) {
		this.gDefense = gDefense;
	}

	public int getGP() {
		return gP;
	}

	public void setGP(int gP) {
		this.gP = gP;
	}

	public int getGC() {
		return gC;
	}

	public void setGC(int gC) {
		this.gC = gC;
	}

	public int getG1b() {
		return g1b;
	}

	public void setG1b(int g1b) {
		this.g1b = g1b;
	}

	public int getG2b() {
		return g2b;
	}

	public void setG2b(int g2b) {
		this.g2b = g2b;
	}

	public int getG3b() {
		return g3b;
	}

	public void setG3b(int g3b) {
		this.g3b = g3b;
	}

	public int getGSs() {
		return gSs;
	}

	public void setGSs(int gSs) {
		this.gSs = gSs;
	}

	public int getGLf() {
		return gLf;
	}

	public void setGLf(int gLf) {
		this.gLf = gLf;
	}

	public int getGCf() {
		return gCf;
	}

	public void setGCf(int gCf) {
		this.gCf = gCf;
	}

	public int getGRf() {
		return gRf;
	}

	public void setGRf(int gRf) {
		this.gRf = gRf;
	}

	public int getGOf() {
		return gOf;
	}

	public void setGOf(int gOf) {
		this.gOf = gOf;
	}

	public Double getGDh() {
		return gDh;
	}

	public void setGDh(Double gDh) {
		this.gDh = gDh;
	}

	public Double getGPh() {
		return gPh;
	}

	public void setGPh(Double gPh) {
		this.gPh = gPh;
	}

	public Double getGPr() {
		return gPr;
	}

	public void setGPr(Double gPr) {
		this.gPr = gPr;
	}

	public PlayerEntity getPlayerEntity() {
		return playerEntity;
	}

	public void setPlayerEntity(PlayerEntity playerEntity) {
		this.playerEntity = playerEntity;
	}

	public TeamEntity getTeamEntity() {
		return teamEntity;
	}

	public void setTeamEntity(TeamEntity teamEntity) {
		this.teamEntity = teamEntity;
	}

	@Override
	public String toString() {
		return "AppearancesEntity{" +
			(year != 0 ? "year=" + year + "," : "") +
			(teamId != null ? " teamId=" + teamId + "," : "") +
			(leagueId != null ? " leagueId=" + leagueId + "," : "") +
			(playerId != null ? " playerId=" + playerId + "," : "") +
			(gAll != null ? " gAll=" + gAll + "," : "") +
			(gs != null ? " gs=" + gs + "," : "") +
			(gBatting != 0 ? "gBatting=" + gBatting + "," : "") +
			(gDefense != null ? " gDefense=" + gDefense + "," : "") +
			(gP != 0 ? "gP=" + gP + "," : "") +
			(gC != 0 ? "gC=" + gC + "," : "") +
			(g1b != 0 ? "g1b=" + g1b + "," : "") +
			(g2b != 0 ? "g2b=" + g2b + "," : "") +
			(g3b != 0 ? "g3b=" + g3b + "," : "") +
			(gSs != 0 ? "gSs=" + gSs + "," : "") +
			(gLf != 0 ? "gLf=" + gLf + "," : "") +
			(gCf != 0 ? "gCf=" + gCf + "," : "") +
			(gRf != 0 ? "gRf=" + gRf + "," : "") +
			(gOf != 0 ? "gOf=" + gOf + "," : "") +
			(gDh != null ? " gDh=" + gDh + "," : "") +
			(gPh != null ? " gPh=" + gPh + "," : "") +
			(gPr != null ? " gPr=" + gPr + "," : "") +
			(playerEntity != null ? " playerEntity=" + playerEntity + "," : "") +
			(teamEntity != null ? " teamEntity=" + teamEntity + "," : "") +
			"}";
	}

}