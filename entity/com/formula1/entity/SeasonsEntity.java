package com.formula1.entity;

import java.io.Serializable;

public class SeasonsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int year;

	private String url;

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	@Override
	public String toString() {
		return "SeasonsEntity{" +
			(year != 0 ? "year=" + year + "," : "") +
			(url != null ? " url=" + url + "," : "") +
			"}";
	}

}