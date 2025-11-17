package com.newsreport.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class EventEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int eventId;

	private String date;

	private String venue;

	private String name;

	private int eventAttendance;

	private ArrayList<NewsReportEntity> newsReportList;

	public int getEventId() {
		return eventId;
	}

	public void setEventId(int eventId) {
		this.eventId = eventId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getVenue() {
		return venue;
	}

	public void setVenue(String venue) {
		this.venue = venue;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getEventAttendance() {
		return eventAttendance;
	}

	public void setEventAttendance(int eventAttendance) {
		this.eventAttendance = eventAttendance;
	}

	public ArrayList<NewsReportEntity> getNewsReportList() {
		return newsReportList;
	}

	public void setNewsReportList(ArrayList<NewsReportEntity> newsReportList) {
		this.newsReportList = newsReportList;
	}

	@Override
	public String toString() {
		return "EventEntity{" +
			(eventId != 0 ? "eventId=" + eventId + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(venue != null ? " venue=" + venue + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(eventAttendance != 0 ? "eventAttendance=" + eventAttendance + "," : "") +
			(newsReportList != null ? " newsReportList=" + newsReportList + "," : "") +
			"}";
	}

}