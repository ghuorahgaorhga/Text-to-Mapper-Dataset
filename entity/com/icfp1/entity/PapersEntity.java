package com.icfp1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PapersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int paperID;

	private String title;

	private ArrayList<AuthorshipEntity> authorshipList;

	public int getPaperID() {
		return paperID;
	}

	public void setPaperID(int paperID) {
		this.paperID = paperID;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public ArrayList<AuthorshipEntity> getAuthorshipList() {
		return authorshipList;
	}

	public void setAuthorshipList(ArrayList<AuthorshipEntity> authorshipList) {
		this.authorshipList = authorshipList;
	}

	@Override
	public String toString() {
		return "PapersEntity{" +
			(paperID != 0 ? "paperID=" + paperID + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(authorshipList != null ? " authorshipList=" + authorshipList + "," : "") +
			"}";
	}

}