package com.book1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BookEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String iSBN;

	private String title;

	private String author;

	private Double purchasePrice;

	private Double salePrice;

	private ArrayList<AuthorEntity> authorList;

	private ArrayList<BooksOrderEntity> booksOrderList;

	public String getISBN() {
		return iSBN;
	}

	public void setISBN(String iSBN) {
		this.iSBN = iSBN;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public Double getPurchasePrice() {
		return purchasePrice;
	}

	public void setPurchasePrice(Double purchasePrice) {
		this.purchasePrice = purchasePrice;
	}

	public Double getSalePrice() {
		return salePrice;
	}

	public void setSalePrice(Double salePrice) {
		this.salePrice = salePrice;
	}

	public ArrayList<AuthorEntity> getAuthorList() {
		return authorList;
	}

	public void setAuthorList(ArrayList<AuthorEntity> authorList) {
		this.authorList = authorList;
	}

	public ArrayList<BooksOrderEntity> getBooksOrderList() {
		return booksOrderList;
	}

	public void setBooksOrderList(ArrayList<BooksOrderEntity> booksOrderList) {
		this.booksOrderList = booksOrderList;
	}

	@Override
	public String toString() {
		return "BookEntity{" +
			(iSBN != null ? " iSBN=" + iSBN + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(author != null ? " author=" + author + "," : "") +
			(purchasePrice != null ? " purchasePrice=" + purchasePrice + "," : "") +
			(salePrice != null ? " salePrice=" + salePrice + "," : "") +
			(authorList != null ? " authorList=" + authorList + "," : "") +
			(booksOrderList != null ? " booksOrderList=" + booksOrderList + "," : "") +
			"}";
	}

}