package com.scholar.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class JournalEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int journalId;

	private String journalName;

	private ArrayList<PaperEntity> paperList;

	public int getJournalId() {
		return journalId;
	}

	public void setJournalId(int journalId) {
		this.journalId = journalId;
	}

	public String getJournalName() {
		return journalName;
	}

	public void setJournalName(String journalName) {
		this.journalName = journalName;
	}

	public ArrayList<PaperEntity> getPaperList() {
		return paperList;
	}

	public void setPaperList(ArrayList<PaperEntity> paperList) {
		this.paperList = paperList;
	}

	@Override
	public String toString() {
		return "JournalEntity{" +
			(journalId != 0 ? "journalId=" + journalId + "," : "") +
			(journalName != null ? " journalName=" + journalName + "," : "") +
			(paperList != null ? " paperList=" + paperList + "," : "") +
			"}";
	}

}