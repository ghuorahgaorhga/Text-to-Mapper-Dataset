package com.baseball1.entity;

import java.io.Serializable;

public class PitchingPostseasonEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String playerId;

	private int year;

	private String round;

	private String teamId;

	private String leagueId;

	private int w;

	private int l;

	private int g;

	private int gs;

	private int cg;

	private int sho;

	private int sv;

	private int ipouts;

	private int h;

	private int er;

	private int hr;

	private int bb;

	private int so;

	private String baopp;

	private Double era;

	private Double ibb;

	private Double wp;

	private Double hbp;

	private Double bk;

	private Double bfp;

	private int gf;

	private int r;

	private Double sh;

	private Double sf;

	private Double gIdp;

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

	public String getRound() {
		return round;
	}

	public void setRound(String round) {
		this.round = round;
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

	public int getW() {
		return w;
	}

	public void setW(int w) {
		this.w = w;
	}

	public int getL() {
		return l;
	}

	public void setL(int l) {
		this.l = l;
	}

	public int getG() {
		return g;
	}

	public void setG(int g) {
		this.g = g;
	}

	public int getGs() {
		return gs;
	}

	public void setGs(int gs) {
		this.gs = gs;
	}

	public int getCg() {
		return cg;
	}

	public void setCg(int cg) {
		this.cg = cg;
	}

	public int getSho() {
		return sho;
	}

	public void setSho(int sho) {
		this.sho = sho;
	}

	public int getSv() {
		return sv;
	}

	public void setSv(int sv) {
		this.sv = sv;
	}

	public int getIpouts() {
		return ipouts;
	}

	public void setIpouts(int ipouts) {
		this.ipouts = ipouts;
	}

	public int getH() {
		return h;
	}

	public void setH(int h) {
		this.h = h;
	}

	public int getEr() {
		return er;
	}

	public void setEr(int er) {
		this.er = er;
	}

	public int getHr() {
		return hr;
	}

	public void setHr(int hr) {
		this.hr = hr;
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

	public String getBaopp() {
		return baopp;
	}

	public void setBaopp(String baopp) {
		this.baopp = baopp;
	}

	public Double getEra() {
		return era;
	}

	public void setEra(Double era) {
		this.era = era;
	}

	public Double getIbb() {
		return ibb;
	}

	public void setIbb(Double ibb) {
		this.ibb = ibb;
	}

	public Double getWp() {
		return wp;
	}

	public void setWp(Double wp) {
		this.wp = wp;
	}

	public Double getHbp() {
		return hbp;
	}

	public void setHbp(Double hbp) {
		this.hbp = hbp;
	}

	public Double getBk() {
		return bk;
	}

	public void setBk(Double bk) {
		this.bk = bk;
	}

	public Double getBfp() {
		return bfp;
	}

	public void setBfp(Double bfp) {
		this.bfp = bfp;
	}

	public int getGf() {
		return gf;
	}

	public void setGf(int gf) {
		this.gf = gf;
	}

	public int getR() {
		return r;
	}

	public void setR(int r) {
		this.r = r;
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

	@Override
	public String toString() {
		return "PitchingPostseasonEntity{" +
			(playerId != null ? " playerId=" + playerId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(round != null ? " round=" + round + "," : "") +
			(teamId != null ? " teamId=" + teamId + "," : "") +
			(leagueId != null ? " leagueId=" + leagueId + "," : "") +
			(w != 0 ? "w=" + w + "," : "") +
			(l != 0 ? "l=" + l + "," : "") +
			(g != 0 ? "g=" + g + "," : "") +
			(gs != 0 ? "gs=" + gs + "," : "") +
			(cg != 0 ? "cg=" + cg + "," : "") +
			(sho != 0 ? "sho=" + sho + "," : "") +
			(sv != 0 ? "sv=" + sv + "," : "") +
			(ipouts != 0 ? "ipouts=" + ipouts + "," : "") +
			(h != 0 ? "h=" + h + "," : "") +
			(er != 0 ? "er=" + er + "," : "") +
			(hr != 0 ? "hr=" + hr + "," : "") +
			(bb != 0 ? "bb=" + bb + "," : "") +
			(so != 0 ? "so=" + so + "," : "") +
			(baopp != null ? " baopp=" + baopp + "," : "") +
			(era != null ? " era=" + era + "," : "") +
			(ibb != null ? " ibb=" + ibb + "," : "") +
			(wp != null ? " wp=" + wp + "," : "") +
			(hbp != null ? " hbp=" + hbp + "," : "") +
			(bk != null ? " bk=" + bk + "," : "") +
			(bfp != null ? " bfp=" + bfp + "," : "") +
			(gf != 0 ? "gf=" + gf + "," : "") +
			(r != 0 ? "r=" + r + "," : "") +
			(sh != null ? " sh=" + sh + "," : "") +
			(sf != null ? " sf=" + sf + "," : "") +
			(gIdp != null ? " gIdp=" + gIdp + "," : "") +
			"}";
	}

}