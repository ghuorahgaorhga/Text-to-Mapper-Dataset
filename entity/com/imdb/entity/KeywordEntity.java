package com.imdb.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class KeywordEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String keyword;

	private ArrayList<TagsEntity> tagsList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getKeyword() {
		return keyword;
	}

	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}

	public ArrayList<TagsEntity> getTagsList() {
		return tagsList;
	}

	public void setTagsList(ArrayList<TagsEntity> tagsList) {
		this.tagsList = tagsList;
	}

	@Override
	public String toString() {
		return "KeywordEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(keyword != null ? " keyword=" + keyword + "," : "") +
			(tagsList != null ? " tagsList=" + tagsList + "," : "") +
			"}";
	}

}