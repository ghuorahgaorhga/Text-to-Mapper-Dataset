package com.imdb.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class GenreEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int gid;

	private String genre;

	private ArrayList<ClassificationEntity> classificationList;

	public int getGid() {
		return gid;
	}

	public void setGid(int gid) {
		this.gid = gid;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public ArrayList<ClassificationEntity> getClassificationList() {
		return classificationList;
	}

	public void setClassificationList(ArrayList<ClassificationEntity> classificationList) {
		this.classificationList = classificationList;
	}

	@Override
	public String toString() {
		return "GenreEntity{" +
			(gid != 0 ? "gid=" + gid + "," : "") +
			(genre != null ? " genre=" + genre + "," : "") +
			(classificationList != null ? " classificationList=" + classificationList + "," : "") +
			"}";
	}

}