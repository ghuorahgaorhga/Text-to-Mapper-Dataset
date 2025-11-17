package com.partyhost.entity;

import java.io.Serializable;

public class PartyHostEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int partyId;

	private int hostId;

	private boolean isMainInCharge;

	private PartyEntity partyEntity;

	private HostEntity hostEntity;

	public int getPartyId() {
		return partyId;
	}

	public void setPartyId(int partyId) {
		this.partyId = partyId;
	}

	public int getHostId() {
		return hostId;
	}

	public void setHostId(int hostId) {
		this.hostId = hostId;
	}

	public boolean getIsMainInCharge() {
		return isMainInCharge;
	}

	public void setIsMainInCharge(boolean isMainInCharge) {
		this.isMainInCharge = isMainInCharge;
	}

	public PartyEntity getPartyEntity() {
		return partyEntity;
	}

	public void setPartyEntity(PartyEntity partyEntity) {
		this.partyEntity = partyEntity;
	}

	public HostEntity getHostEntity() {
		return hostEntity;
	}

	public void setHostEntity(HostEntity hostEntity) {
		this.hostEntity = hostEntity;
	}

	@Override
	public String toString() {
		return "PartyHostEntity{" +
			(partyId != 0 ? "partyId=" + partyId + "," : "") +
			(hostId != 0 ? "hostId=" + hostId + "," : "") +
			(isMainInCharge != false ? "isMainInCharge=" + isMainInCharge + "," : "") +
			(partyEntity != null ? " partyEntity=" + partyEntity + "," : "") +
			(hostEntity != null ? " hostEntity=" + hostEntity + "," : "") +
			"}";
	}

}