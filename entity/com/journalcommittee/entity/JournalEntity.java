package com.journalcommittee.entity;

import java.io.Serializable;

public class JournalEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int journalId;

	private String date;

	private String theme;

	private int sales;

	private JournalCommitteeEntity journalCommitteeEntity;

	public int getJournalId() {
		return journalId;
	}

	public void setJournalId(int journalId) {
		this.journalId = journalId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getTheme() {
		return theme;
	}

	public void setTheme(String theme) {
		this.theme = theme;
	}

	public int getSales() {
		return sales;
	}

	public void setSales(int sales) {
		this.sales = sales;
	}

	public JournalCommitteeEntity getJournalCommitteeEntity() {
		return journalCommitteeEntity;
	}

	public void setJournalCommitteeEntity(JournalCommitteeEntity journalCommitteeEntity) {
		this.journalCommitteeEntity = journalCommitteeEntity;
	}

	@Override
	public String toString() {
		return "JournalEntity{" +
			(journalId != 0 ? "journalId=" + journalId + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(theme != null ? " theme=" + theme + "," : "") +
			(sales != 0 ? "sales=" + sales + "," : "") +
			(journalCommitteeEntity != null ? " journalCommitteeEntity=" + journalCommitteeEntity + "," : "") +
			"}";
	}

}