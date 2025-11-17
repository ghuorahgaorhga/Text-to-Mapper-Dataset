package com.book2.entity;

import java.io.Serializable;

public class BookEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int bookId;

	private String title;

	private Double issues;

	private String writer;

	private PublicationEntity publicationEntity;

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Double getIssues() {
		return issues;
	}

	public void setIssues(Double issues) {
		this.issues = issues;
	}

	public String getWriter() {
		return writer;
	}

	public void setWriter(String writer) {
		this.writer = writer;
	}

	public PublicationEntity getPublicationEntity() {
		return publicationEntity;
	}

	public void setPublicationEntity(PublicationEntity publicationEntity) {
		this.publicationEntity = publicationEntity;
	}

	@Override
	public String toString() {
		return "BookEntity{" +
			(bookId != 0 ? "bookId=" + bookId + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(issues != null ? " issues=" + issues + "," : "") +
			(writer != null ? " writer=" + writer + "," : "") +
			(publicationEntity != null ? " publicationEntity=" + publicationEntity + "," : "") +
			"}";
	}

}