package com.aan1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AffiliationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int affiliationId;

	private String name;

	private String address;

	private ArrayList<AuthorEntity> authorList;

	private ArrayList<PaperEntity> paperList;

	public int getAffiliationId() {
		return affiliationId;
	}

	public void setAffiliationId(int affiliationId) {
		this.affiliationId = affiliationId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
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
		return "AffiliationEntity{" +
			(affiliationId != 0 ? "affiliationId=" + affiliationId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(address != null ? " address=" + address + "," : "") +
			(authorList != null ? " authorList=" + authorList + "," : "") +
			(paperList != null ? " paperList=" + paperList + "," : "") +
			"}";
	}

}