package com.newsreport.entity;

import java.io.Serializable;

public class NewsReportEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int journalistId;

	private int eventId;

	private String workType;

	private EventEntity eventEntity;

	private JournalistEntity journalistEntity;

	public int getJournalistId() {
		return journalistId;
	}

	public void setJournalistId(int journalistId) {
		this.journalistId = journalistId;
	}

	public int getEventId() {
		return eventId;
	}

	public void setEventId(int eventId) {
		this.eventId = eventId;
	}

	public String getWorkType() {
		return workType;
	}

	public void setWorkType(String workType) {
		this.workType = workType;
	}

	public EventEntity getEventEntity() {
		return eventEntity;
	}

	public void setEventEntity(EventEntity eventEntity) {
		this.eventEntity = eventEntity;
	}

	public JournalistEntity getJournalistEntity() {
		return journalistEntity;
	}

	public void setJournalistEntity(JournalistEntity journalistEntity) {
		this.journalistEntity = journalistEntity;
	}

	@Override
	public String toString() {
		return "NewsReportEntity{" +
			(journalistId != 0 ? "journalistId=" + journalistId + "," : "") +
			(eventId != 0 ? "eventId=" + eventId + "," : "") +
			(workType != null ? " workType=" + workType + "," : "") +
			(eventEntity != null ? " eventEntity=" + eventEntity + "," : "") +
			(journalistEntity != null ? " journalistEntity=" + journalistEntity + "," : "") +
			"}";
	}

}