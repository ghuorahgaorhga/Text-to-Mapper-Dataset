package com.programshare.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProgramEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int programId;

	private String name;

	private String origin;

	private Double launch;

	private String owner;

	private ArrayList<BroadcastEntity> broadcastList;

	private ArrayList<BroadcastShareEntity> broadcastShareList;

	public int getProgramId() {
		return programId;
	}

	public void setProgramId(int programId) {
		this.programId = programId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public Double getLaunch() {
		return launch;
	}

	public void setLaunch(Double launch) {
		this.launch = launch;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public ArrayList<BroadcastEntity> getBroadcastList() {
		return broadcastList;
	}

	public void setBroadcastList(ArrayList<BroadcastEntity> broadcastList) {
		this.broadcastList = broadcastList;
	}

	public ArrayList<BroadcastShareEntity> getBroadcastShareList() {
		return broadcastShareList;
	}

	public void setBroadcastShareList(ArrayList<BroadcastShareEntity> broadcastShareList) {
		this.broadcastShareList = broadcastShareList;
	}

	@Override
	public String toString() {
		return "ProgramEntity{" +
			(programId != 0 ? "programId=" + programId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(origin != null ? " origin=" + origin + "," : "") +
			(launch != null ? " launch=" + launch + "," : "") +
			(owner != null ? " owner=" + owner + "," : "") +
			(broadcastList != null ? " broadcastList=" + broadcastList + "," : "") +
			(broadcastShareList != null ? " broadcastShareList=" + broadcastShareList + "," : "") +
			"}";
	}

}