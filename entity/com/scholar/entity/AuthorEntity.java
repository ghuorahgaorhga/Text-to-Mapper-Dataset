package com.scholar.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AuthorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int authorId;

	private String authorName;

	private ArrayList<PaperEntity> paperList;

	public int getAuthorId() {
		return authorId;
	}

	public void setAuthorId(int authorId) {
		this.authorId = authorId;
	}

	public String getAuthorName() {
		return authorName;
	}

	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}

	public ArrayList<PaperEntity> getPaperList() {
		return paperList;
	}

	public void setPaperList(ArrayList<PaperEntity> paperList) {
		this.paperList = paperList;
	}

	@Override
	public String toString() {
		return "AuthorEntity{" +
			(authorId != 0 ? "authorId=" + authorId + "," : "") +
			(authorName != null ? " authorName=" + authorName + "," : "") +
			(paperList != null ? " paperList=" + paperList + "," : "") +
			"}";
	}

}