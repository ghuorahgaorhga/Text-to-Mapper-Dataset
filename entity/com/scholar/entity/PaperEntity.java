package com.scholar.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PaperEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int paperId;

	private String title;

	private int venueId;

	private int year;

	private int numCiting;

	private int numCitedBy;

	private int journalId;

	private VenueEntity venueEntity;

	private JournalEntity journalEntity;

	private ArrayList<PaperEntity> paperList;

	private ArrayList<KeyphraseEntity> keyphraseList;

	private ArrayList<AuthorEntity> authorList;

	public int getPaperId() {
		return paperId;
	}

	public void setPaperId(int paperId) {
		this.paperId = paperId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getVenueId() {
		return venueId;
	}

	public void setVenueId(int venueId) {
		this.venueId = venueId;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public int getNumCiting() {
		return numCiting;
	}

	public void setNumCiting(int numCiting) {
		this.numCiting = numCiting;
	}

	public int getNumCitedBy() {
		return numCitedBy;
	}

	public void setNumCitedBy(int numCitedBy) {
		this.numCitedBy = numCitedBy;
	}

	public int getJournalId() {
		return journalId;
	}

	public void setJournalId(int journalId) {
		this.journalId = journalId;
	}

	public VenueEntity getVenueEntity() {
		return venueEntity;
	}

	public void setVenueEntity(VenueEntity venueEntity) {
		this.venueEntity = venueEntity;
	}

	public JournalEntity getJournalEntity() {
		return journalEntity;
	}

	public void setJournalEntity(JournalEntity journalEntity) {
		this.journalEntity = journalEntity;
	}

	public ArrayList<PaperEntity> getPaperList() {
		return paperList;
	}

	public void setPaperList(ArrayList<PaperEntity> paperList) {
		this.paperList = paperList;
	}

	public ArrayList<KeyphraseEntity> getKeyphraseList() {
		return keyphraseList;
	}

	public void setKeyphraseList(ArrayList<KeyphraseEntity> keyphraseList) {
		this.keyphraseList = keyphraseList;
	}

	public ArrayList<AuthorEntity> getAuthorList() {
		return authorList;
	}

	public void setAuthorList(ArrayList<AuthorEntity> authorList) {
		this.authorList = authorList;
	}

	@Override
	public String toString() {
		return "PaperEntity{" +
			(paperId != 0 ? "paperId=" + paperId + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(venueId != 0 ? "venueId=" + venueId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(numCiting != 0 ? "numCiting=" + numCiting + "," : "") +
			(numCitedBy != 0 ? "numCitedBy=" + numCitedBy + "," : "") +
			(journalId != 0 ? "journalId=" + journalId + "," : "") +
			(venueEntity != null ? " venueEntity=" + venueEntity + "," : "") +
			(journalEntity != null ? " journalEntity=" + journalEntity + "," : "") +
			(paperList != null ? " paperList=" + paperList + "," : "") +
			(keyphraseList != null ? " keyphraseList=" + keyphraseList + "," : "") +
			(authorList != null ? " authorList=" + authorList + "," : "") +
			"}";
	}

}