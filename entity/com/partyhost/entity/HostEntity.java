package com.partyhost.entity;

import java.io.Serializable;

public class HostEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int hostId;

	private String name;

	private String nationality;

	private String age;

	private PartyHostEntity partyHostEntity;

	public int getHostId() {
		return hostId;
	}

	public void setHostId(int hostId) {
		this.hostId = hostId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public PartyHostEntity getPartyHostEntity() {
		return partyHostEntity;
	}

	public void setPartyHostEntity(PartyHostEntity partyHostEntity) {
		this.partyHostEntity = partyHostEntity;
	}

	@Override
	public String toString() {
		return "HostEntity{" +
			(hostId != 0 ? "hostId=" + hostId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(age != null ? " age=" + age + "," : "") +
			(partyHostEntity != null ? " partyHostEntity=" + partyHostEntity + "," : "") +
			"}";
	}

}