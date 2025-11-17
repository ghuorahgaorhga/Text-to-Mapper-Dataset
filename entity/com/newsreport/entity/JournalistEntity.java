package com.newsreport.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class JournalistEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int journalistId;

	private String name;

	private String nationality;

	private String age;

	private int yearsWorking;

	private ArrayList<NewsReportEntity> newsReportList;

	public int getJournalistId() {
		return journalistId;
	}

	public void setJournalistId(int journalistId) {
		this.journalistId = journalistId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public int getYearsWorking() {
		return yearsWorking;
	}

	public void setYearsWorking(int yearsWorking) {
		this.yearsWorking = yearsWorking;
	}

	public ArrayList<NewsReportEntity> getNewsReportList() {
		return newsReportList;
	}

	public void setNewsReportList(ArrayList<NewsReportEntity> newsReportList) {
		this.newsReportList = newsReportList;
	}

	@Override
	public String toString() {
		return "JournalistEntity{" +
			(journalistId != 0 ? "journalistId=" + journalistId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(age != null ? " age=" + age + "," : "") +
			(yearsWorking != 0 ? "yearsWorking=" + yearsWorking + "," : "") +
			(newsReportList != null ? " newsReportList=" + newsReportList + "," : "") +
			"}";
	}

}