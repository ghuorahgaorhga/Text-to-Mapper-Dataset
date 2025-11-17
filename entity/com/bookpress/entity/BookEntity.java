package com.bookpress.entity;

import java.io.Serializable;

public class BookEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int bookId;

	private String title;

	private String bookSeries;

	private int authorId;

	private int pressId;

	private String saleAmount;

	private String releaseDate;

	private PressEntity pressEntity;

	private AuthorEntity authorEntity;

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

	public String getBookSeries() {
		return bookSeries;
	}

	public void setBookSeries(String bookSeries) {
		this.bookSeries = bookSeries;
	}

	public int getAuthorId() {
		return authorId;
	}

	public void setAuthorId(int authorId) {
		this.authorId = authorId;
	}

	public int getPressId() {
		return pressId;
	}

	public void setPressId(int pressId) {
		this.pressId = pressId;
	}

	public String getSaleAmount() {
		return saleAmount;
	}

	public void setSaleAmount(String saleAmount) {
		this.saleAmount = saleAmount;
	}

	public String getReleaseDate() {
		return releaseDate;
	}

	public void setReleaseDate(String releaseDate) {
		this.releaseDate = releaseDate;
	}

	public PressEntity getPressEntity() {
		return pressEntity;
	}

	public void setPressEntity(PressEntity pressEntity) {
		this.pressEntity = pressEntity;
	}

	public AuthorEntity getAuthorEntity() {
		return authorEntity;
	}

	public void setAuthorEntity(AuthorEntity authorEntity) {
		this.authorEntity = authorEntity;
	}

	@Override
	public String toString() {
		return "BookEntity{" +
			(bookId != 0 ? "bookId=" + bookId + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(bookSeries != null ? " bookSeries=" + bookSeries + "," : "") +
			(authorId != 0 ? "authorId=" + authorId + "," : "") +
			(pressId != 0 ? "pressId=" + pressId + "," : "") +
			(saleAmount != null ? " saleAmount=" + saleAmount + "," : "") +
			(releaseDate != null ? " releaseDate=" + releaseDate + "," : "") +
			(pressEntity != null ? " pressEntity=" + pressEntity + "," : "") +
			(authorEntity != null ? " authorEntity=" + authorEntity + "," : "") +
			"}";
	}

}