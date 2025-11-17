package com.bbcchannels.entity;

import java.io.Serializable;

public class ProgramEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int programId;

	private Double startYear;

	private String title;

	private int directorId;

	private int channelId;

	private ChannelEntity channelEntity;

	private DirectorEntity directorEntity;

	public int getProgramId() {
		return programId;
	}

	public void setProgramId(int programId) {
		this.programId = programId;
	}

	public Double getStartYear() {
		return startYear;
	}

	public void setStartYear(Double startYear) {
		this.startYear = startYear;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getDirectorId() {
		return directorId;
	}

	public void setDirectorId(int directorId) {
		this.directorId = directorId;
	}

	public int getChannelId() {
		return channelId;
	}

	public void setChannelId(int channelId) {
		this.channelId = channelId;
	}

	public ChannelEntity getChannelEntity() {
		return channelEntity;
	}

	public void setChannelEntity(ChannelEntity channelEntity) {
		this.channelEntity = channelEntity;
	}

	public DirectorEntity getDirectorEntity() {
		return directorEntity;
	}

	public void setDirectorEntity(DirectorEntity directorEntity) {
		this.directorEntity = directorEntity;
	}

	@Override
	public String toString() {
		return "ProgramEntity{" +
			(programId != 0 ? "programId=" + programId + "," : "") +
			(startYear != null ? " startYear=" + startYear + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(directorId != 0 ? "directorId=" + directorId + "," : "") +
			(channelId != 0 ? "channelId=" + channelId + "," : "") +
			(channelEntity != null ? " channelEntity=" + channelEntity + "," : "") +
			(directorEntity != null ? " directorEntity=" + directorEntity + "," : "") +
			"}";
	}

}