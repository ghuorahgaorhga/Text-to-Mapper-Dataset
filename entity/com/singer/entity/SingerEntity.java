package com.singer.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class SingerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int singerId;

	private String name;

	private Double birthYear;

	private Double netWorthMillions;

	private String citizenship;

	private ArrayList<SongEntity> songList;

	public int getSingerId() {
		return singerId;
	}

	public void setSingerId(int singerId) {
		this.singerId = singerId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getBirthYear() {
		return birthYear;
	}

	public void setBirthYear(Double birthYear) {
		this.birthYear = birthYear;
	}

	public Double getNetWorthMillions() {
		return netWorthMillions;
	}

	public void setNetWorthMillions(Double netWorthMillions) {
		this.netWorthMillions = netWorthMillions;
	}

	public String getCitizenship() {
		return citizenship;
	}

	public void setCitizenship(String citizenship) {
		this.citizenship = citizenship;
	}

	public ArrayList<SongEntity> getSongList() {
		return songList;
	}

	public void setSongList(ArrayList<SongEntity> songList) {
		this.songList = songList;
	}

	@Override
	public String toString() {
		return "SingerEntity{" +
			(singerId != 0 ? "singerId=" + singerId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(birthYear != null ? " birthYear=" + birthYear + "," : "") +
			(netWorthMillions != null ? " netWorthMillions=" + netWorthMillions + "," : "") +
			(citizenship != null ? " citizenship=" + citizenship + "," : "") +
			(songList != null ? " songList=" + songList + "," : "") +
			"}";
	}

}