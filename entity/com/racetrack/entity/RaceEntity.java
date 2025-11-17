package com.racetrack.entity;

import java.io.Serializable;

public class RaceEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int raceId;

	private String name;

	private String clazz;

	private String date;

	private String trackId;

	private TrackEntity trackEntity;

	public int getRaceId() {
		return raceId;
	}

	public void setRaceId(int raceId) {
		this.raceId = raceId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getClazz() {
		return clazz;
	}

	public void setClazz(String clazz) {
		this.clazz = clazz;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getTrackId() {
		return trackId;
	}

	public void setTrackId(String trackId) {
		this.trackId = trackId;
	}

	public TrackEntity getTrackEntity() {
		return trackEntity;
	}

	public void setTrackEntity(TrackEntity trackEntity) {
		this.trackEntity = trackEntity;
	}

	@Override
	public String toString() {
		return "RaceEntity{" +
			(raceId != 0 ? "raceId=" + raceId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(clazz != null ? " clazz=" + clazz + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(trackId != null ? " trackId=" + trackId + "," : "") +
			(trackEntity != null ? " trackEntity=" + trackEntity + "," : "") +
			"}";
	}

}