package com.baseball1.entity;

import java.io.Serializable;

public class FieldingEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String playerId;

	private int year;

	private int stint;

	private String teamId;

	private String leagueId;

	private String pos;

	private int g;

	private Double gs;

	private Double innOuts;

	private Double po;

	private Double a;

	private Double e;

	private Double dp;

	private Double pb;

	private Double wp;

	private Double sb;

	private Double cs;

	private Double zr;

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

	public Double getPo() {
		return po;
	}

	public void setPo(Double po) {
		this.po = po;
	}

	public Double getA() {
		return a;
	}

	public void setA(Double a) {
		this.a = a;
	}

	public Double getE() {
		return e;
	}

	public void setE(Double e) {
		this.e = e;
	}

	public Double getDp() {
		return dp;
	}

	public void setDp(Double dp) {
		this.dp = dp;
	}

	public Double getPb() {
		return pb;
	}

	public void setPb(Double pb) {
		this.pb = pb;
	}

	public Double getWp() {
		return wp;
	}

	public void setWp(Double wp) {
		this.wp = wp;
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

	public Double getZr() {
		return zr;
	}

	public void setZr(Double zr) {
		this.zr = zr;
	}

	public PlayerEntity getPlayerEntity() {
		return playerEntity;
	}

	public void setPlayerEntity(PlayerEntity playerEntity) {
		this.playerEntity = playerEntity;
	}

	@Override
	public String toString() {
		return "FieldingEntity{" +
			(playerId != null ? " playerId=" + playerId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(stint != 0 ? "stint=" + stint + "," : "") +
			(teamId != null ? " teamId=" + teamId + "," : "") +
			(leagueId != null ? " leagueId=" + leagueId + "," : "") +
			(pos != null ? " pos=" + pos + "," : "") +
			(g != 0 ? "g=" + g + "," : "") +
			(gs != null ? " gs=" + gs + "," : "") +
			(innOuts != null ? " innOuts=" + innOuts + "," : "") +
			(po != null ? " po=" + po + "," : "") +
			(a != null ? " a=" + a + "," : "") +
			(e != null ? " e=" + e + "," : "") +
			(dp != null ? " dp=" + dp + "," : "") +
			(pb != null ? " pb=" + pb + "," : "") +
			(wp != null ? " wp=" + wp + "," : "") +
			(sb != null ? " sb=" + sb + "," : "") +
			(cs != null ? " cs=" + cs + "," : "") +
			(zr != null ? " zr=" + zr + "," : "") +
			(playerEntity != null ? " playerEntity=" + playerEntity + "," : "") +
			"}";
	}

}