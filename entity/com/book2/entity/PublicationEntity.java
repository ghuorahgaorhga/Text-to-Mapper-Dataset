package com.book2.entity;

import java.io.Serializable;

public class PublicationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int publicationId;

	private int bookId;

	private String publisher;

	private String publicationDate;

	private Double price;

	private BookEntity bookEntity;

	public int getPublicationId() {
		return publicationId;
	}

	public void setPublicationId(int publicationId) {
		this.publicationId = publicationId;
	}

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public String getPublisher() {
		return publisher;
	}

	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}

	public String getPublicationDate() {
		return publicationDate;
	}

	public void setPublicationDate(String publicationDate) {
		this.publicationDate = publicationDate;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public BookEntity getBookEntity() {
		return bookEntity;
	}

	public void setBookEntity(BookEntity bookEntity) {
		this.bookEntity = bookEntity;
	}

	@Override
	public String toString() {
		return "PublicationEntity{" +
			(publicationId != 0 ? "publicationId=" + publicationId + "," : "") +
			(bookId != 0 ? "bookId=" + bookId + "," : "") +
			(publisher != null ? " publisher=" + publisher + "," : "") +
			(publicationDate != null ? " publicationDate=" + publicationDate + "," : "") +
			(price != null ? " price=" + price + "," : "") +
			(bookEntity != null ? " bookEntity=" + bookEntity + "," : "") +
			"}";
	}

}