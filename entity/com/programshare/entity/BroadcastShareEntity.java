package com.programshare.entity;

import java.io.Serializable;

public class BroadcastShareEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int channelId;

	private int programId;

	private String date;

	private Double shareInPercent;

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

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public Double getShareInPercent() {
		return shareInPercent;
	}

	public void setShareInPercent(Double shareInPercent) {
		this.shareInPercent = shareInPercent;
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
		return "BroadcastShareEntity{" +
			(channelId != 0 ? "channelId=" + channelId + "," : "") +
			(programId != 0 ? "programId=" + programId + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(shareInPercent != null ? " shareInPercent=" + shareInPercent + "," : "") +
			(programEntity != null ? " programEntity=" + programEntity + "," : "") +
			(channelEntity != null ? " channelEntity=" + channelEntity + "," : "") +
			"}";
	}

}