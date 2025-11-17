package com.culturecompany.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BookClubEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int bookClubId;

	private int year;

	private String authorOrEditor;

	private String bookTitle;

	private String publisher;

	private String category;

	private String result;

	private ArrayList<CultureCompanyEntity> cultureCompanyList;

	public int getBookClubId() {
		return bookClubId;
	}

	public void setBookClubId(int bookClubId) {
		this.bookClubId = bookClubId;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getAuthorOrEditor() {
		return authorOrEditor;
	}

	public void setAuthorOrEditor(String authorOrEditor) {
		this.authorOrEditor = authorOrEditor;
	}

	public String getBookTitle() {
		return bookTitle;
	}

	public void setBookTitle(String bookTitle) {
		this.bookTitle = bookTitle;
	}

	public String getPublisher() {
		return publisher;
	}

	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public ArrayList<CultureCompanyEntity> getCultureCompanyList() {
		return cultureCompanyList;
	}

	public void setCultureCompanyList(ArrayList<CultureCompanyEntity> cultureCompanyList) {
		this.cultureCompanyList = cultureCompanyList;
	}

	@Override
	public String toString() {
		return "BookClubEntity{" +
			(bookClubId != 0 ? "bookClubId=" + bookClubId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(authorOrEditor != null ? " authorOrEditor=" + authorOrEditor + "," : "") +
			(bookTitle != null ? " bookTitle=" + bookTitle + "," : "") +
			(publisher != null ? " publisher=" + publisher + "," : "") +
			(category != null ? " category=" + category + "," : "") +
			(result != null ? " result=" + result + "," : "") +
			(cultureCompanyList != null ? " cultureCompanyList=" + cultureCompanyList + "," : "") +
			"}";
	}

}