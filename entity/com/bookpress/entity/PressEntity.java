package com.bookpress.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PressEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int pressId;

	private String name;

	private Double monthProfitsBillion;

	private Double yearProfitsBillion;

	private ArrayList<BookEntity> bookList;

	public int getPressId() {
		return pressId;
	}

	public void setPressId(int pressId) {
		this.pressId = pressId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getMonthProfitsBillion() {
		return monthProfitsBillion;
	}

	public void setMonthProfitsBillion(Double monthProfitsBillion) {
		this.monthProfitsBillion = monthProfitsBillion;
	}

	public Double getYearProfitsBillion() {
		return yearProfitsBillion;
	}

	public void setYearProfitsBillion(Double yearProfitsBillion) {
		this.yearProfitsBillion = yearProfitsBillion;
	}

	public ArrayList<BookEntity> getBookList() {
		return bookList;
	}

	public void setBookList(ArrayList<BookEntity> bookList) {
		this.bookList = bookList;
	}

	@Override
	public String toString() {
		return "PressEntity{" +
			(pressId != 0 ? "pressId=" + pressId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(monthProfitsBillion != null ? " monthProfitsBillion=" + monthProfitsBillion + "," : "") +
			(yearProfitsBillion != null ? " yearProfitsBillion=" + yearProfitsBillion + "," : "") +
			(bookList != null ? " bookList=" + bookList + "," : "") +
			"}";
	}

}