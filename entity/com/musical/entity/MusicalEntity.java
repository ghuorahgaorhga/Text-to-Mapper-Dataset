package com.musical.entity;

import java.io.Serializable;
import java.util.ArrayList;

public class MusicalEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int musicalId;

	private String name;

	private int year;

	private String award;

	private String category;

	private String nominee;

	private String result;

	private ArrayList<ActorEntity> actorList;

	public int getMusicalId() {
		return musicalId;
	}

	public void setMusicalId(int musicalId) {
		this.musicalId = musicalId;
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

	public String getAward() {
		return award;
	}

	public void setAward(String award) {
		this.award = award;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getNominee() {
		return nominee;
	}

	public void setNominee(String nominee) {
		this.nominee = nominee;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public ArrayList<ActorEntity> getActorList() {
		return actorList;
	}

	public void setActorList(ArrayList<ActorEntity> actorList) {
		this.actorList = actorList;
	}

	@Override
	public String toString() {
		return "MusicalEntity{" +
			(musicalId != 0 ? "musicalId=" + musicalId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(award != null ? " award=" + award + "," : "") +
			(category != null ? " category=" + category + "," : "") +
			(nominee != null ? " nominee=" + nominee + "," : "") +
			(result != null ? " result=" + result + "," : "") +
			(actorList != null ? " actorList=" + actorList + "," : "") +
			"}";
	}

}