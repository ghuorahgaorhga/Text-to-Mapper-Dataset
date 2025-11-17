package com.partypeople.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PartyEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int partyId;

	private String minister;

	private String tookOffice;

	private String leftOffice;

	private int regionId;

	private String partyName;

	private RegionEntity regionEntity;

	private ArrayList<MemberEntity> memberList;

	private ArrayList<PartyEventsEntity> partyEventsList;

	public int getPartyId() {
		return partyId;
	}

	public void setPartyId(int partyId) {
		this.partyId = partyId;
	}

	public String getMinister() {
		return minister;
	}

	public void setMinister(String minister) {
		this.minister = minister;
	}

	public String getTookOffice() {
		return tookOffice;
	}

	public void setTookOffice(String tookOffice) {
		this.tookOffice = tookOffice;
	}

	public String getLeftOffice() {
		return leftOffice;
	}

	public void setLeftOffice(String leftOffice) {
		this.leftOffice = leftOffice;
	}

	public int getRegionId() {
		return regionId;
	}

	public void setRegionId(int regionId) {
		this.regionId = regionId;
	}

	public String getPartyName() {
		return partyName;
	}

	public void setPartyName(String partyName) {
		this.partyName = partyName;
	}

	public RegionEntity getRegionEntity() {
		return regionEntity;
	}

	public void setRegionEntity(RegionEntity regionEntity) {
		this.regionEntity = regionEntity;
	}

	public ArrayList<MemberEntity> getMemberList() {
		return memberList;
	}

	public void setMemberList(ArrayList<MemberEntity> memberList) {
		this.memberList = memberList;
	}

	public ArrayList<PartyEventsEntity> getPartyEventsList() {
		return partyEventsList;
	}

	public void setPartyEventsList(ArrayList<PartyEventsEntity> partyEventsList) {
		this.partyEventsList = partyEventsList;
	}

	@Override
	public String toString() {
		return "PartyEntity{" +
			(partyId != 0 ? "partyId=" + partyId + "," : "") +
			(minister != null ? " minister=" + minister + "," : "") +
			(tookOffice != null ? " tookOffice=" + tookOffice + "," : "") +
			(leftOffice != null ? " leftOffice=" + leftOffice + "," : "") +
			(regionId != 0 ? "regionId=" + regionId + "," : "") +
			(partyName != null ? " partyName=" + partyName + "," : "") +
			(regionEntity != null ? " regionEntity=" + regionEntity + "," : "") +
			(memberList != null ? " memberList=" + memberList + "," : "") +
			(partyEventsList != null ? " partyEventsList=" + partyEventsList + "," : "") +
			"}";
	}

}