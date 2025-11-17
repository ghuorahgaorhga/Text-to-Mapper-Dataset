package com.bookpress.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AuthorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int authorId;

	private String name;

	private int age;

	private String gender;

	private ArrayList<BookEntity> bookList;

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

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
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
			(authorId != 0 ? "authorId=" + authorId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(gender != null ? " gender=" + gender + "," : "") +
			(bookList != null ? " bookList=" + bookList + "," : "") +
			"}";
	}

}