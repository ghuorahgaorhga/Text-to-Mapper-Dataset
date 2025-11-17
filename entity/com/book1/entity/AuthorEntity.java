package com.book1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AuthorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double idAuthor;

	private String name;

	private ArrayList<BookEntity> bookList;

	public Double getIdAuthor() {
		return idAuthor;
	}

	public void setIdAuthor(Double idAuthor) {
		this.idAuthor = idAuthor;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<BookEntity> getBookList() {
		return bookList;
	}

	public void setBookList(ArrayList<BookEntity> bookList) {
		this.bookList = bookList;
	}

	@Override
	public String toString() {
		return "AuthorEntity{" +
			(idAuthor != null ? " idAuthor=" + idAuthor + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(bookList != null ? " bookList=" + bookList + "," : "") +
			"}";
	}

}