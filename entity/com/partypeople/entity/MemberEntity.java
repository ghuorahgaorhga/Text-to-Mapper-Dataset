package com.partypeople.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MemberEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int memberId;

	private String memberName;

	private String partyId;

	private String inOffice;

	private PartyEntity partyEntity;

	private ArrayList<PartyEventsEntity> partyEventsList;

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	public String getMemberName() {
		return memberName;
	}

	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}

	public String getPartyId() {
		return partyId;
	}

	public void setPartyId(String partyId) {
		this.partyId = partyId;
	}

	public String getInOffice() {
		return inOffice;
	}

	public void setInOffice(String inOffice) {
		this.inOffice = inOffice;
	}

	public PartyEntity getPartyEntity() {
		return partyEntity;
	}

	public void setPartyEntity(PartyEntity partyEntity) {
		this.partyEntity = partyEntity;
	}

	public ArrayList<PartyEventsEntity> getPartyEventsList() {
		return partyEventsList;
	}

	public void setPartyEventsList(ArrayList<PartyEventsEntity> partyEventsList) {
		this.partyEventsList = partyEventsList;
	}

	@Override
	public String toString() {
		return "MemberEntity{" +
			(memberId != 0 ? "memberId=" + memberId + "," : "") +
			(memberName != null ? " memberName=" + memberName + "," : "") +
			(partyId != null ? " partyId=" + partyId + "," : "") +
			(inOffice != null ? " inOffice=" + inOffice + "," : "") +
			(partyEntity != null ? " partyEntity=" + partyEntity + "," : "") +
			(partyEventsList != null ? " partyEventsList=" + partyEventsList + "," : "") +
			"}";
	}

}