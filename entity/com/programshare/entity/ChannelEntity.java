package com.programshare.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ChannelEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int channelId;

	private String name;

	private String owner;

	private Double shareInPercent;

	private Double ratingInPercent;

	private ArrayList<BroadcastEntity> broadcastList;

	private BroadcastShareEntity broadcastShareEntity;

	public int getChannelId() {
		return channelId;
	}

	public void setChannelId(int channelId) {
		this.channelId = channelId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public Double getShareInPercent() {
		return shareInPercent;
	}

	public void setShareInPercent(Double shareInPercent) {
		this.shareInPercent = shareInPercent;
	}

	public Double getRatingInPercent() {
		return ratingInPercent;
	}

	public void setRatingInPercent(Double ratingInPercent) {
		this.ratingInPercent = ratingInPercent;
	}

	public ArrayList<BroadcastEntity> getBroadcastList() {
		return broadcastList;
	}

	public void setBroadcastList(ArrayList<BroadcastEntity> broadcastList) {
		this.broadcastList = broadcastList;
	}

	public BroadcastShareEntity getBroadcastShareEntity() {
		return broadcastShareEntity;
	}

	public void setBroadcastShareEntity(BroadcastShareEntity broadcastShareEntity) {
		this.broadcastShareEntity = broadcastShareEntity;
	}

	@Override
	public String toString() {
		return "ChannelEntity{" +
			(channelId != 0 ? "channelId=" + channelId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(owner != null ? " owner=" + owner + "," : "") +
			(shareInPercent != null ? " shareInPercent=" + shareInPercent + "," : "") +
			(ratingInPercent != null ? " ratingInPercent=" + ratingInPercent + "," : "") +
			(broadcastList != null ? " broadcastList=" + broadcastList + "," : "") +
			(broadcastShareEntity != null ? " broadcastShareEntity=" + broadcastShareEntity + "," : "") +
			"}";
	}

}