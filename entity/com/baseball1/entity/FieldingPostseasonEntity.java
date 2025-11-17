package com.baseball1.entity;

import java.io.Serializable;

public class FieldingPostseasonEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String playerId;

	private int year;

	private String teamId;

	private String leagueId;

	private String round;

	private String pos;

	private int g;

	private Double gs;

	private Double innOuts;

	private int po;

	private int a;

	private int e;

	private int dp;

	private int tp;

	private Double pb;

	private Double sb;

	private Double cs;

	private TeamEntity teamEntity;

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

	public String getRound() {
		return round;
	}

	public void setRound(String round) {
		this.round = round;
	}

	public String getPos() {
		return pos;
	}

	public void setPos(String pos) {
		this.pos = pos;
	}

	public int getG() {
		return g;
	}

	public void setG(int g) {
		this.g = g;
	}

	public Double getGs() {
		return gs;
	}

	public void setGs(Double gs) {
		this.gs = gs;
	}

	public Double getInnOuts() {
		return innOuts;
	}

	public void setInnOuts(Double innOuts) {
		this.innOuts = innOuts;
	}

	public int getPo() {
		return po;
	}

	public void setPo(int po) {
		this.po = po;
	}

	public int getA() {
		return a;
	}

	public void setA(int a) {
		this.a = a;
	}

	public int getE() {
		return e;
	}

	public void setE(int e) {
		this.e = e;
	}

	public int getDp() {
		return dp;
	}

	public void setDp(int dp) {
		this.dp = dp;
	}

	public int getTp() {
		return tp;
	}

	public void setTp(int tp) {
		this.tp = tp;
	}

	public Double getPb() {
		return pb;
	}

	public void setPb(Double pb) {
		this.pb = pb;
	}

	public Double getSb() {
		return sb;
	}

	public void setSb(Double sb) {
		this.sb = sb;
	}

	public Double getCs() {
		return cs;
	}

	public void setCs(Double cs) {
		this.cs = cs;
	}

	public TeamEntity getTeamEntity() {
		return teamEntity;
	}

	public void setTeamEntity(TeamEntity teamEntity) {
		this.teamEntity = teamEntity;
	}

	public PlayerEntity getPlayerEntity() {
		return playerEntity;
	}

	public void setPlayerEntity(PlayerEntity playerEntity) {
		this.playerEntity = playerEntity;
	}

	@Override
	public String toString() {
		return "FieldingPostseasonEntity{" +
			(playerId != null ? " playerId=" + playerId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(teamId != null ? " teamId=" + teamId + "," : "") +
			(leagueId != null ? " leagueId=" + leagueId + "," : "") +
			(round != null ? " round=" + round + "," : "") +
			(pos != null ? " pos=" + pos + "," : "") +
			(g != 0 ? "g=" + g + "," : "") +
			(gs != null ? " gs=" + gs + "," : "") +
			(innOuts != null ? " innOuts=" + innOuts + "," : "") +
			(po != 0 ? "po=" + po + "," : "") +
			(a != 0 ? "a=" + a + "," : "") +
			(e != 0 ? "e=" + e + "," : "") +
			(dp != 0 ? "dp=" + dp + "," : "") +
			(tp != 0 ? "tp=" + tp + "," : "") +
			(pb != null ? " pb=" + pb + "," : "") +
			(sb != null ? " sb=" + sb + "," : "") +
			(cs != null ? " cs=" + cs + "," : "") +
			(teamEntity != null ? " teamEntity=" + teamEntity + "," : "") +
			(playerEntity != null ? " playerEntity=" + playerEntity + "," : "") +
			"}";
	}

}