package com.book1.entity;

import java.io.Serializable;

public class AuthorBookEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String iSBN;

	private Double author;

	public String getISBN() {
		return iSBN;
	}

	public void setISBN(String iSBN) {
		this.iSBN = iSBN;
	}

	public Double getAuthor() {
		return author;
	}

	public void setAuthor(Double author) {
		this.author = author;
	}

	@Override
	public String toString() {
		return "AuthorBookEntity{" +
			(iSBN != null ? " iSBN=" + iSBN + "," : "") +
			(author != null ? " author=" + author + "," : "") +
			"}";
	}

}