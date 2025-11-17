package com.solvencyii.entity;

import java.io.Serializable;

public class ChannelsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int channelId;

	private String otherDetails;

	public int getChannelId() {
		return channelId;
	}

	public void setChannelId(int channelId) {
		this.channelId = channelId;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	@Override
	public String toString() {
		return "ChannelsEntity{" +
			(channelId != 0 ? "channelId=" + channelId + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			"}";
	}

}