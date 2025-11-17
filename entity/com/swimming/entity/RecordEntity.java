package com.swimming.entity;

import java.io.Serializable;

public class RecordEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int iD;

	private String result;

	private int swimmerId;

	private int eventId;

	private SwimmerEntity swimmerEntity;

	private EventEntity eventEntity;

	public int getID() {
		return iD;
	}

	public void setID(int iD) {
		this.iD = iD;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public int getSwimmerId() {
		return swimmerId;
	}

	public void setSwimmerId(int swimmerId) {
		this.swimmerId = swimmerId;
	}

	public int getEventId() {
		return eventId;
	}

	public void setEventId(int eventId) {
		this.eventId = eventId;
	}

	public SwimmerEntity getSwimmerEntity() {
		return swimmerEntity;
	}

	public void setSwimmerEntity(SwimmerEntity swimmerEntity) {
		this.swimmerEntity = swimmerEntity;
	}

	public EventEntity getEventEntity() {
		return eventEntity;
	}

	public void setEventEntity(EventEntity eventEntity) {
		this.eventEntity = eventEntity;
	}

	@Override
	public String toString() {
		return "RecordEntity{" +
			(iD != 0 ? "iD=" + iD + "," : "") +
			(result != null ? " result=" + result + "," : "") +
			(swimmerId != 0 ? "swimmerId=" + swimmerId + "," : "") +
			(eventId != 0 ? "eventId=" + eventId + "," : "") +
			(swimmerEntity != null ? " swimmerEntity=" + swimmerEntity + "," : "") +
			(eventEntity != null ? " eventEntity=" + eventEntity + "," : "") +
			"}";
	}

}