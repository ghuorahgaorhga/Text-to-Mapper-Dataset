package com.music4.entity;

import java.io.Serializable;

public class MusicFestivalEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int iD;

	private String musicFestival;

	private String dateOfCeremony;

	private String category;

	private int volume;

	private String result;

	private VolumeEntity volumeEntity;

	public int getID() {
		return iD;
	}

	public void setID(int iD) {
		this.iD = iD;
	}

	public String getMusicFestival() {
		return musicFestival;
	}

	public void setMusicFestival(String musicFestival) {
		this.musicFestival = musicFestival;
	}

	public String getDateOfCeremony() {
		return dateOfCeremony;
	}

	public void setDateOfCeremony(String dateOfCeremony) {
		this.dateOfCeremony = dateOfCeremony;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public int getVolume() {
		return volume;
	}

	public void setVolume(int volume) {
		this.volume = volume;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public VolumeEntity getVolumeEntity() {
		return volumeEntity;
	}

	public void setVolumeEntity(VolumeEntity volumeEntity) {
		this.volumeEntity = volumeEntity;
	}

	@Override
	public String toString() {
		return "MusicFestivalEntity{" +
			(iD != 0 ? "iD=" + iD + "," : "") +
			(musicFestival != null ? " musicFestival=" + musicFestival + "," : "") +
			(dateOfCeremony != null ? " dateOfCeremony=" + dateOfCeremony + "," : "") +
			(category != null ? " category=" + category + "," : "") +
			(volume != 0 ? "volume=" + volume + "," : "") +
			(result != null ? " result=" + result + "," : "") +
			(volumeEntity != null ? " volumeEntity=" + volumeEntity + "," : "") +
			"}";
	}

}