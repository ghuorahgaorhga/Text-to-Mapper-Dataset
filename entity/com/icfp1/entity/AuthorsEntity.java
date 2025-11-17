package com.icfp1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AuthorsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int authID;

	private String lname;

	private String fname;

	private ArrayList<AuthorshipEntity> authorshipList;

	public int getAuthID() {
		return authID;
	}

	public void setAuthID(int authID) {
		this.authID = authID;
	}

	public String getLname() {
		return lname;
	}

	public void setLname(String lname) {
		this.lname = lname;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public ArrayList<AuthorshipEntity> getAuthorshipList() {
		return authorshipList;
	}

	public void setAuthorshipList(ArrayList<AuthorshipEntity> authorshipList) {
		this.authorshipList = authorshipList;
	}

	@Override
	public String toString() {
		return "AuthorsEntity{" +
			(authID != 0 ? "authID=" + authID + "," : "") +
			(lname != null ? " lname=" + lname + "," : "") +
			(fname != null ? " fname=" + fname + "," : "") +
			(authorshipList != null ? " authorshipList=" + authorshipList + "," : "") +
			"}";
	}

}