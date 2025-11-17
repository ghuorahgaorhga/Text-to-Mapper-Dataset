package com.baseball1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TeamEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int year;

	private String leagueId;

	private String teamId;

	private String franchiseId;

	private String divId;

	private int rank;

	private int g;

	private Double ghome;

	private int w;

	private int l;

	private String divWin;

	private String wcWin;

	private String lgWin;

	private String wsWin;

	private int r;

	private int ab;

	private int h;

	private int dbl;

	private int triple;

	private int hr;

	private int bb;

	private Double so;

	private Double sb;

	private Double cs;

	private Double hbp;

	private Double sf;

	private int ra;

	private int er;

	private Double era;

	private int cg;

	private int sho;

	private int sv;

	private int ipouts;

	private int ha;

	private int hra;

	private int bba;

	private int soa;

	private int e;

	private Double dp;

	private Double fp;

	private String name;

	private String park;

	private Double attendance;

	private int bpf;

	private int ppf;

	private String teamIdBr;

	private String teamIdLahman45;

	private String teamIdRetro;

	private ArrayList<AppearancesEntity> appearancesList;

	private ArrayList<BattingPostseasonEntity> battingPostseasonList;

	private ArrayList<HomeGameEntity> homeGameList;

	private ArrayList<ManagerEntity> managerList;

	private ArrayList<ManagerHalfEntity> managerHalfList;

	private ArrayList<FieldingPostseasonEntity> fieldingPostseasonList;

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getLeagueId() {
		return leagueId;
	}

	public void setLeagueId(String leagueId) {
		this.leagueId = leagueId;
	}

	public String getTeamId() {
		return teamId;
	}

	public void setTeamId(String teamId) {
		this.teamId = teamId;
	}

	public String getFranchiseId() {
		return franchiseId;
	}

	public void setFranchiseId(String franchiseId) {
		this.franchiseId = franchiseId;
	}

	public String getDivId() {
		return divId;
	}

	public void setDivId(String divId) {
		this.divId = divId;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public int getG() {
		return g;
	}

	public void setG(int g) {
		this.g = g;
	}

	public Double getGhome() {
		return ghome;
	}

	public void setGhome(Double ghome) {
		this.ghome = ghome;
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

	public String getDivWin() {
		return divWin;
	}

	public void setDivWin(String divWin) {
		this.divWin = divWin;
	}

	public String getWcWin() {
		return wcWin;
	}

	public void setWcWin(String wcWin) {
		this.wcWin = wcWin;
	}

	public String getLgWin() {
		return lgWin;
	}

	public void setLgWin(String lgWin) {
		this.lgWin = lgWin;
	}

	public String getWsWin() {
		return wsWin;
	}

	public void setWsWin(String wsWin) {
		this.wsWin = wsWin;
	}

	public int getR() {
		return r;
	}

	public void setR(int r) {
		this.r = r;
	}

	public int getAb() {
		return ab;
	}

	public void setAb(int ab) {
		this.ab = ab;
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

	public int getBb() {
		return bb;
	}

	public void setBb(int bb) {
		this.bb = bb;
	}

	public Double getSo() {
		return so;
	}

	public void setSo(Double so) {
		this.so = so;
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

	public Double getHbp() {
		return hbp;
	}

	public void setHbp(Double hbp) {
		this.hbp = hbp;
	}

	public Double getSf() {
		return sf;
	}

	public void setSf(Double sf) {
		this.sf = sf;
	}

	public int getRa() {
		return ra;
	}

	public void setRa(int ra) {
		this.ra = ra;
	}

	public int getEr() {
		return er;
	}

	public void setEr(int er) {
		this.er = er;
	}

	public Double getEra() {
		return era;
	}

	public void setEra(Double era) {
		this.era = era;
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

	public int getHa() {
		return ha;
	}

	public void setHa(int ha) {
		this.ha = ha;
	}

	public int getHra() {
		return hra;
	}

	public void setHra(int hra) {
		this.hra = hra;
	}

	public int getBba() {
		return bba;
	}

	public void setBba(int bba) {
		this.bba = bba;
	}

	public int getSoa() {
		return soa;
	}

	public void setSoa(int soa) {
		this.soa = soa;
	}

	public int getE() {
		return e;
	}

	public void setE(int e) {
		this.e = e;
	}

	public Double getDp() {
		return dp;
	}

	public void setDp(Double dp) {
		this.dp = dp;
	}

	public Double getFp() {
		return fp;
	}

	public void setFp(Double fp) {
		this.fp = fp;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPark() {
		return park;
	}

	public void setPark(String park) {
		this.park = park;
	}

	public Double getAttendance() {
		return attendance;
	}

	public void setAttendance(Double attendance) {
		this.attendance = attendance;
	}

	public int getBpf() {
		return bpf;
	}

	public void setBpf(int bpf) {
		this.bpf = bpf;
	}

	public int getPpf() {
		return ppf;
	}

	public void setPpf(int ppf) {
		this.ppf = ppf;
	}

	public String getTeamIdBr() {
		return teamIdBr;
	}

	public void setTeamIdBr(String teamIdBr) {
		this.teamIdBr = teamIdBr;
	}

	public String getTeamIdLahman45() {
		return teamIdLahman45;
	}

	public void setTeamIdLahman45(String teamIdLahman45) {
		this.teamIdLahman45 = teamIdLahman45;
	}

	public String getTeamIdRetro() {
		return teamIdRetro;
	}

	public void setTeamIdRetro(String teamIdRetro) {
		this.teamIdRetro = teamIdRetro;
	}

	public ArrayList<AppearancesEntity> getAppearancesList() {
		return appearancesList;
	}

	public void setAppearancesList(ArrayList<AppearancesEntity> appearancesList) {
		this.appearancesList = appearancesList;
	}

	public ArrayList<BattingPostseasonEntity> getBattingPostseasonList() {
		return battingPostseasonList;
	}

	public void setBattingPostseasonList(ArrayList<BattingPostseasonEntity> battingPostseasonList) {
		this.battingPostseasonList = battingPostseasonList;
	}

	public ArrayList<HomeGameEntity> getHomeGameList() {
		return homeGameList;
	}

	public void setHomeGameList(ArrayList<HomeGameEntity> homeGameList) {
		this.homeGameList = homeGameList;
	}

	public ArrayList<ManagerEntity> getManagerList() {
		return managerList;
	}

	public void setManagerList(ArrayList<ManagerEntity> managerList) {
		this.managerList = managerList;
	}

	public ArrayList<ManagerHalfEntity> getManagerHalfList() {
		return managerHalfList;
	}

	public void setManagerHalfList(ArrayList<ManagerHalfEntity> managerHalfList) {
		this.managerHalfList = managerHalfList;
	}

	public ArrayList<FieldingPostseasonEntity> getFieldingPostseasonList() {
		return fieldingPostseasonList;
	}

	public void setFieldingPostseasonList(ArrayList<FieldingPostseasonEntity> fieldingPostseasonList) {
		this.fieldingPostseasonList = fieldingPostseasonList;
	}

	@Override
	public String toString() {
		return "TeamEntity{" +
			(year != 0 ? "year=" + year + "," : "") +
			(leagueId != null ? " leagueId=" + leagueId + "," : "") +
			(teamId != null ? " teamId=" + teamId + "," : "") +
			(franchiseId != null ? " franchiseId=" + franchiseId + "," : "") +
			(divId != null ? " divId=" + divId + "," : "") +
			(rank != 0 ? "rank=" + rank + "," : "") +
			(g != 0 ? "g=" + g + "," : "") +
			(ghome != null ? " ghome=" + ghome + "," : "") +
			(w != 0 ? "w=" + w + "," : "") +
			(l != 0 ? "l=" + l + "," : "") +
			(divWin != null ? " divWin=" + divWin + "," : "") +
			(wcWin != null ? " wcWin=" + wcWin + "," : "") +
			(lgWin != null ? " lgWin=" + lgWin + "," : "") +
			(wsWin != null ? " wsWin=" + wsWin + "," : "") +
			(r != 0 ? "r=" + r + "," : "") +
			(ab != 0 ? "ab=" + ab + "," : "") +
			(h != 0 ? "h=" + h + "," : "") +
			(dbl != 0 ? "dbl=" + dbl + "," : "") +
			(triple != 0 ? "triple=" + triple + "," : "") +
			(hr != 0 ? "hr=" + hr + "," : "") +
			(bb != 0 ? "bb=" + bb + "," : "") +
			(so != null ? " so=" + so + "," : "") +
			(sb != null ? " sb=" + sb + "," : "") +
			(cs != null ? " cs=" + cs + "," : "") +
			(hbp != null ? " hbp=" + hbp + "," : "") +
			(sf != null ? " sf=" + sf + "," : "") +
			(ra != 0 ? "ra=" + ra + "," : "") +
			(er != 0 ? "er=" + er + "," : "") +
			(era != null ? " era=" + era + "," : "") +
			(cg != 0 ? "cg=" + cg + "," : "") +
			(sho != 0 ? "sho=" + sho + "," : "") +
			(sv != 0 ? "sv=" + sv + "," : "") +
			(ipouts != 0 ? "ipouts=" + ipouts + "," : "") +
			(ha != 0 ? "ha=" + ha + "," : "") +
			(hra != 0 ? "hra=" + hra + "," : "") +
			(bba != 0 ? "bba=" + bba + "," : "") +
			(soa != 0 ? "soa=" + soa + "," : "") +
			(e != 0 ? "e=" + e + "," : "") +
			(dp != null ? " dp=" + dp + "," : "") +
			(fp != null ? " fp=" + fp + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(park != null ? " park=" + park + "," : "") +
			(attendance != null ? " attendance=" + attendance + "," : "") +
			(bpf != 0 ? "bpf=" + bpf + "," : "") +
			(ppf != 0 ? "ppf=" + ppf + "," : "") +
			(teamIdBr != null ? " teamIdBr=" + teamIdBr + "," : "") +
			(teamIdLahman45 != null ? " teamIdLahman45=" + teamIdLahman45 + "," : "") +
			(teamIdRetro != null ? " teamIdRetro=" + teamIdRetro + "," : "") +
			(appearancesList != null ? " appearancesList=" + appearancesList + "," : "") +
			(battingPostseasonList != null ? " battingPostseasonList=" + battingPostseasonList + "," : "") +
			(homeGameList != null ? " homeGameList=" + homeGameList + "," : "") +
			(managerList != null ? " managerList=" + managerList + "," : "") +
			(managerHalfList != null ? " managerHalfList=" + managerHalfList + "," : "") +
			(fieldingPostseasonList != null ? " fieldingPostseasonList=" + fieldingPostseasonList + "," : "") +
			"}";
	}

}