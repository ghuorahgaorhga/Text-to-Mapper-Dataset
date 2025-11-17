package com.bbcchannels.entity;

import java.io.Serializable;

public class DirectorAdminEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int directorId;

	private int channelId;

	private boolean isFirstDirector;

	private ChannelEntity channelEntity;

	private DirectorEntity directorEntity;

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

	public boolean getIsFirstDirector() {
		return isFirstDirector;
	}

	public void setIsFirstDirector(boolean isFirstDirector) {
		this.isFirstDirector = isFirstDirector;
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
		return "DirectorAdminEntity{" +
			(directorId != 0 ? "directorId=" + directorId + "," : "") +
			(channelId != 0 ? "channelId=" + channelId + "," : "") +
			(isFirstDirector != false ? "isFirstDirector=" + isFirstDirector + "," : "") +
			(channelEntity != null ? " channelEntity=" + channelEntity + "," : "") +
			(directorEntity != null ? " directorEntity=" + directorEntity + "," : "") +
			"}";
	}

}