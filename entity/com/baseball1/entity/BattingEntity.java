package com.baseball1.entity;

import java.io.Serializable;

public class BattingEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String playerId;

	private int year;

	private int stint;

	private String teamId;

	private String leagueId;

	private int g;

	private Double ab;

	private Double r;

	private Double h;

	private Double dbl;

	private Double triple;

	private Double hr;

	private Double rbi;

	private Double sb;

	private Double cs;

	private Double bb;

	private Double so;

	private Double ibb;

	private Double hbp;

	private Double sh;

	private Double sf;

	private Double gIdp;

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

	public int getG() {
		return g;
	}

	public void setG(int g) {
		this.g = g;
	}

	public Double getAb() {
		return ab;
	}

	public void setAb(Double ab) {
		this.ab = ab;
	}

	public Double getR() {
		return r;
	}

	public void setR(Double r) {
		this.r = r;
	}

	public Double getH() {
		return h;
	}

	public void setH(Double h) {
		this.h = h;
	}

	public Double getDbl() {
		return dbl;
	}

	public void setDbl(Double dbl) {
		this.dbl = dbl;
	}

	public Double getTriple() {
		return triple;
	}

	public void setTriple(Double triple) {
		this.triple = triple;
	}

	public Double getHr() {
		return hr;
	}

	public void setHr(Double hr) {
		this.hr = hr;
	}

	public Double getRbi() {
		return rbi;
	}

	public void setRbi(Double rbi) {
		this.rbi = rbi;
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

	public Double getBb() {
		return bb;
	}

	public void setBb(Double bb) {
		this.bb = bb;
	}

	public Double getSo() {
		return so;
	}

	public void setSo(Double so) {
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

	public PlayerEntity getPlayerEntity() {
		return playerEntity;
	}

	public void setPlayerEntity(PlayerEntity playerEntity) {
		this.playerEntity = playerEntity;
	}

	@Override
	public String toString() {
		return "BattingEntity{" +
			(playerId != null ? " playerId=" + playerId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(stint != 0 ? "stint=" + stint + "," : "") +
			(teamId != null ? " teamId=" + teamId + "," : "") +
			(leagueId != null ? " leagueId=" + leagueId + "," : "") +
			(g != 0 ? "g=" + g + "," : "") +
			(ab != null ? " ab=" + ab + "," : "") +
			(r != null ? " r=" + r + "," : "") +
			(h != null ? " h=" + h + "," : "") +
			(dbl != null ? " dbl=" + dbl + "," : "") +
			(triple != null ? " triple=" + triple + "," : "") +
			(hr != null ? " hr=" + hr + "," : "") +
			(rbi != null ? " rbi=" + rbi + "," : "") +
			(sb != null ? " sb=" + sb + "," : "") +
			(cs != null ? " cs=" + cs + "," : "") +
			(bb != null ? " bb=" + bb + "," : "") +
			(so != null ? " so=" + so + "," : "") +
			(ibb != null ? " ibb=" + ibb + "," : "") +
			(hbp != null ? " hbp=" + hbp + "," : "") +
			(sh != null ? " sh=" + sh + "," : "") +
			(sf != null ? " sf=" + sf + "," : "") +
			(gIdp != null ? " gIdp=" + gIdp + "," : "") +
			(playerEntity != null ? " playerEntity=" + playerEntity + "," : "") +
			"}";
	}

}