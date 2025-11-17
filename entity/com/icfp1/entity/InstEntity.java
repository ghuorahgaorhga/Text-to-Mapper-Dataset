package com.icfp1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class InstEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int instID;

	private String name;

	private String country;

	private ArrayList<AuthorshipEntity> authorshipList;

	public int getInstID() {
		return instID;
	}

	public void setInstID(int instID) {
		this.instID = instID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public ArrayList<AuthorshipEntity> getAuthorshipList() {
		return authorshipList;
	}

	public void setAuthorshipList(ArrayList<AuthorshipEntity> authorshipList) {
		this.authorshipList = authorshipList;
	}

	@Override
	public String toString() {
		return "InstEntity{" +
			(instID != 0 ? "instID=" + instID + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(authorshipList != null ? " authorshipList=" + authorshipList + "," : "") +
			"}";
	}

}