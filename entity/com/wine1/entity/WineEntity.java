package com.wine1.entity;

import java.io.Serializable;

public class WineEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int no;

	private String grape;

	private String winery;

	private String appelation;

	private String state;

	private String name;

	private int year;

	private int price;

	private int score;

	private int cases;

	private String drink;

	private AppellationsEntity appellationsEntity;

	private GrapesEntity grapesEntity;

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public String getGrape() {
		return grape;
	}

	public void setGrape(String grape) {
		this.grape = grape;
	}

	public String getWinery() {
		return winery;
	}

	public void setWinery(String winery) {
		this.winery = winery;
	}

	public String getAppelation() {
		return appelation;
	}

	public void setAppelation(String appelation) {
		this.appelation = appelation;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public int getCases() {
		return cases;
	}

	public void setCases(int cases) {
		this.cases = cases;
	}

	public String getDrink() {
		return drink;
	}

	public void setDrink(String drink) {
		this.drink = drink;
	}

	public AppellationsEntity getAppellationsEntity() {
		return appellationsEntity;
	}

	public void setAppellationsEntity(AppellationsEntity appellationsEntity) {
		this.appellationsEntity = appellationsEntity;
	}

	public GrapesEntity getGrapesEntity() {
		return grapesEntity;
	}

	public void setGrapesEntity(GrapesEntity grapesEntity) {
		this.grapesEntity = grapesEntity;
	}

	@Override
	public String toString() {
		return "WineEntity{" +
			(no != 0 ? "no=" + no + "," : "") +
			(grape != null ? " grape=" + grape + "," : "") +
			(winery != null ? " winery=" + winery + "," : "") +
			(appelation != null ? " appelation=" + appelation + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(price != 0 ? "price=" + price + "," : "") +
			(score != 0 ? "score=" + score + "," : "") +
			(cases != 0 ? "cases=" + cases + "," : "") +
			(drink != null ? " drink=" + drink + "," : "") +
			(appellationsEntity != null ? " appellationsEntity=" + appellationsEntity + "," : "") +
			(grapesEntity != null ? " grapesEntity=" + grapesEntity + "," : "") +
			"}";
	}

}