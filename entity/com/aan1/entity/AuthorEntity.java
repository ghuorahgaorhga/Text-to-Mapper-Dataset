package com.aan1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AuthorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int authorId;

	private String name;

	private String email;

	private ArrayList<AffiliationEntity> affiliationList;

	private ArrayList<PaperEntity> paperList;

	public int getAuthorId() {
		return authorId;
	}

	public void setAuthorId(int authorId) {
		this.authorId = authorId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public ArrayList<AffiliationEntity> getAffiliationList() {
		return affiliationList;
	}

	public void setAffiliationList(ArrayList<AffiliationEntity> affiliationList) {
		this.affiliationList = affiliationList;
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
			(name != null ? " name=" + name + "," : "") +
			(email != null ? " email=" + email + "," : "") +
			(affiliationList != null ? " affiliationList=" + affiliationList + "," : "") +
			(paperList != null ? " paperList=" + paperList + "," : "") +
			"}";
	}

}