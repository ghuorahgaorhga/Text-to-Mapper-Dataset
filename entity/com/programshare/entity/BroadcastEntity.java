package com.programshare.entity;

import java.io.Serializable;

public class BroadcastEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int channelId;

	private int programId;

	private String timeOfDay;

	private ProgramEntity programEntity;

	private ChannelEntity channelEntity;

	public int getChannelId() {
		return channelId;
	}

	public void setChannelId(int channelId) {
		this.channelId = channelId;
	}

	public int getProgramId() {
		return programId;
	}

	public void setProgramId(int programId) {
		this.programId = programId;
	}

	public String getTimeOfDay() {
		return timeOfDay;
	}

	public void setTimeOfDay(String timeOfDay) {
		this.timeOfDay = timeOfDay;
	}

	public ProgramEntity getProgramEntity() {
		return programEntity;
	}

	public void setProgramEntity(ProgramEntity programEntity) {
		this.programEntity = programEntity;
	}

	public ChannelEntity getChannelEntity() {
		return channelEntity;
	}

	public void setChannelEntity(ChannelEntity channelEntity) {
		this.channelEntity = channelEntity;
	}

	@Override
	public String toString() {
		return "BroadcastEntity{" +
			(channelId != 0 ? "channelId=" + channelId + "," : "") +
			(programId != 0 ? "programId=" + programId + "," : "") +
			(timeOfDay != null ? " timeOfDay=" + timeOfDay + "," : "") +
			(programEntity != null ? " programEntity=" + programEntity + "," : "") +
			(channelEntity != null ? " channelEntity=" + channelEntity + "," : "") +
			"}";
	}

}