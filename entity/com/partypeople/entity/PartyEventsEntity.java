package com.partypeople.entity;

import java.io.Serializable;

public class PartyEventsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int eventId;

	private String eventName;

	private int partyId;

	private int memberInChargeId;

	private MemberEntity memberEntity;

	private PartyEntity partyEntity;

	public int getEventId() {
		return eventId;
	}

	public void setEventId(int eventId) {
		this.eventId = eventId;
	}

	public String getEventName() {
		return eventName;
	}

	public void setEventName(String eventName) {
		this.eventName = eventName;
	}

	public int getPartyId() {
		return partyId;
	}

	public void setPartyId(int partyId) {
		this.partyId = partyId;
	}

	public int getMemberInChargeId() {
		return memberInChargeId;
	}

	public void setMemberInChargeId(int memberInChargeId) {
		this.memberInChargeId = memberInChargeId;
	}

	public MemberEntity getMemberEntity() {
		return memberEntity;
	}

	public void setMemberEntity(MemberEntity memberEntity) {
		this.memberEntity = memberEntity;
	}

	public PartyEntity getPartyEntity() {
		return partyEntity;
	}

	public void setPartyEntity(PartyEntity partyEntity) {
		this.partyEntity = partyEntity;
	}

	@Override
	public String toString() {
		return "PartyEventsEntity{" +
			(eventId != 0 ? "eventId=" + eventId + "," : "") +
			(eventName != null ? " eventName=" + eventName + "," : "") +
			(partyId != 0 ? "partyId=" + partyId + "," : "") +
			(memberInChargeId != 0 ? "memberInChargeId=" + memberInChargeId + "," : "") +
			(memberEntity != null ? " memberEntity=" + memberEntity + "," : "") +
			(partyEntity != null ? " partyEntity=" + partyEntity + "," : "") +
			"}";
	}

}