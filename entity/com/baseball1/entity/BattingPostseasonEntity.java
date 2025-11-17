package com.baseball1.entity;

import java.io.Serializable;

public class BattingPostseasonEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int year;

	private String round;

	private String playerId;

	private String teamId;

	private String leagueId;

	private int g;

	private int ab;

	private int r;

	private int h;

	private int dbl;

	private int triple;

	private int hr;

	private int rbi;

	private int sb;

	private Double cs;

	private int bb;

	private int so;

	private Double ibb;

	private Double hbp;

	private Double sh;

	private Double sf;

	private Double gIdp;

	private TeamEntity teamEntity;

	private PlayerEntity playerEntity;

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getRound() {
		return round;
	}

	public void setRound(String round) {
		this.round = round;
	}

	public String getPlayerId() {
		return playerId;
	}

	public void setPlayerId(String playerId) {
		this.playerId = playerId;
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

	public int getG() {
		return g;
	}

	public void setG(int g) {
		this.g = g;
	}

	public int getAb() {
		return ab;
	}

	public void setAb(int ab) {
		this.ab = ab;
	}

	public int getR() {
		return r;
	}

	public void setR(int r) {
		this.r = r;
	}

	public int getH() {
		return h;
	}

	public void setH(int h) {
		this.h = h;
	}

	public int getDbl() {
		return dbl;
	}

	public void setDbl(int dbl) {
		this.dbl = dbl;
	}

	public int getTriple() {
		return triple;
	}

	public void setTriple(int triple) {
		this.triple = triple;
	}

	public int getHr() {
		return hr;
	}

	public void setHr(int hr) {
		this.hr = hr;
	}

	public int getRbi() {
		return rbi;
	}

	public void setRbi(int rbi) {
		this.rbi = rbi;
	}

	public int getSb() {
		return sb;
	}

	public void setSb(int sb) {
		this.sb = sb;
	}

	public Double getCs() {
		return cs;
	}

	public void setCs(Double cs) {
		this.cs = cs;
	}

	public int getBb() {
		return bb;
	}

	public void setBb(int bb) {
		this.bb = bb;
	}

	public int getSo() {
		return so;
	}

	public void setSo(int so) {
		this.so = so;
	}

	public Double getIbb() {
		return ibb;
	}

	public void setIbb(Double ibb) {
		this.ibb = ibb;
	}

	public Double getHbp() {
		return hbp;
	}

	public void setHbp(Double hbp) {
		this.hbp = hbp;
	}

	public Double getSh() {
		return sh;
	}

	public void setSh(Double sh) {
		this.sh = sh;
	}

	public Double getSf() {
		return sf;
	}

	public void setSf(Double sf) {
		this.sf = sf;
	}

	public Double getGIdp() {
		return gIdp;
	}

	public void setGIdp(Double gIdp) {
		this.gIdp = gIdp;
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
		return "BattingPostseasonEntity{" +
			(year != 0 ? "year=" + year + "," : "") +
			(round != null ? " round=" + round + "," : "") +
			(playerId != null ? " playerId=" + playerId + "," : "") +
			(teamId != null ? " teamId=" + teamId + "," : "") +
			(leagueId != null ? " leagueId=" + leagueId + "," : "") +
			(g != 0 ? "g=" + g + "," : "") +
			(ab != 0 ? "ab=" + ab + "," : "") +
			(r != 0 ? "r=" + r + "," : "") +
			(h != 0 ? "h=" + h + "," : "") +
			(dbl != 0 ? "dbl=" + dbl + "," : "") +
			(triple != 0 ? "triple=" + triple + "," : "") +
			(hr != 0 ? "hr=" + hr + "," : "") +
			(rbi != 0 ? "rbi=" + rbi + "," : "") +
			(sb != 0 ? "sb=" + sb + "," : "") +
			(cs != null ? " cs=" + cs + "," : "") +
			(bb != 0 ? "bb=" + bb + "," : "") +
			(so != 0 ? "so=" + so + "," : "") +
			(ibb != null ? " ibb=" + ibb + "," : "") +
			(hbp != null ? " hbp=" + hbp + "," : "") +
			(sh != null ? " sh=" + sh + "," : "") +
			(sf != null ? " sf=" + sf + "," : "") +
			(gIdp != null ? " gIdp=" + gIdp + "," : "") +
			(teamEntity != null ? " teamEntity=" + teamEntity + "," : "") +
			(playerEntity != null ? " playerEntity=" + playerEntity + "," : "") +
			"}";
	}

}