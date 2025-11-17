package com.bbcchannels.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ChannelEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int channelId;

	private String name;

	private String analogueTerrestrialChannel;

	private String digitalTerrestrialChannel;

	private String internet;

	private ArrayList<ProgramEntity> programList;

	private ArrayList<DirectorAdminEntity> directorAdminList;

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

	public String getAnalogueTerrestrialChannel() {
		return analogueTerrestrialChannel;
	}

	public void setAnalogueTerrestrialChannel(String analogueTerrestrialChannel) {
		this.analogueTerrestrialChannel = analogueTerrestrialChannel;
	}

	public String getDigitalTerrestrialChannel() {
		return digitalTerrestrialChannel;
	}

	public void setDigitalTerrestrialChannel(String digitalTerrestrialChannel) {
		this.digitalTerrestrialChannel = digitalTerrestrialChannel;
	}

	public String getInternet() {
		return internet;
	}

	public void setInternet(String internet) {
		this.internet = internet;
	}

	public ArrayList<ProgramEntity> getProgramList() {
		return programList;
	}

	public void setProgramList(ArrayList<ProgramEntity> programList) {
		this.programList = programList;
	}

	public ArrayList<DirectorAdminEntity> getDirectorAdminList() {
		return directorAdminList;
	}

	public void setDirectorAdminList(ArrayList<DirectorAdminEntity> directorAdminList) {
		this.directorAdminList = directorAdminList;
	}

	@Override
	public String toString() {
		return "ChannelEntity{" +
			(channelId != 0 ? "channelId=" + channelId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(analogueTerrestrialChannel != null ? " analogueTerrestrialChannel=" + analogueTerrestrialChannel + "," : "") +
			(digitalTerrestrialChannel != null ? " digitalTerrestrialChannel=" + digitalTerrestrialChannel + "," : "") +
			(internet != null ? " internet=" + internet + "," : "") +
			(programList != null ? " programList=" + programList + "," : "") +
			(directorAdminList != null ? " directorAdminList=" + directorAdminList + "," : "") +
			"}";
	}

}