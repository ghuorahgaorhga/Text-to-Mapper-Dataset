package com.aan1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PaperEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String paperId;

	private String title;

	private String venue;

	private int year;

	private ArrayList<AffiliationEntity> affiliationList;

	private ArrayList<AuthorEntity> authorList;

	private ArrayList<PaperEntity> paperList;

	public String getPaperId() {
		return paperId;
	}

	public void setPaperId(String paperId) {
		this.paperId = paperId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getVenue() {
		return venue;
	}

	public void setVenue(String venue) {
		this.venue = venue;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public ArrayList<AffiliationEntity> getAffiliationList() {
		return affiliationList;
	}

	public void setAffiliationList(ArrayList<AffiliationEntity> affiliationList) {
		this.affiliationList = affiliationList;
	}

	public ArrayList<AuthorEntity> getAuthorList() {
		return authorList;
	}

	public void setAuthorList(ArrayList<AuthorEntity> authorList) {
		this.authorList = authorList;
	}

	public ArrayList<PaperEntity> getPaperList() {
		return paperList;
	}

	public void setPaperList(ArrayList<PaperEntity> paperList) {
		this.paperList = paperList;
	}

	@Override
	public String toString() {
		return "PaperEntity{" +
			(paperId != null ? " paperId=" + paperId + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(venue != null ? " venue=" + venue + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(affiliationList != null ? " affiliationList=" + affiliationList + "," : "") +
			(authorList != null ? " authorList=" + authorList + "," : "") +
			(paperList != null ? " paperList=" + paperList + "," : "") +
			"}";
	}

}