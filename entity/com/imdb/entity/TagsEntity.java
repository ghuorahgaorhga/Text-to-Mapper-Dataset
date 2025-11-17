package com.imdb.entity;

import java.io.Serializable;

public class TagsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private int msid;

	private int kid;

	private KeywordEntity keywordEntity;

	private CopyrightEntity copyrightEntity;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getMsid() {
		return msid;
	}

	public void setMsid(int msid) {
		this.msid = msid;
	}

	public int getKid() {
		return kid;
	}

	public void setKid(int kid) {
		this.kid = kid;
	}

	public KeywordEntity getKeywordEntity() {
		return keywordEntity;
	}

	public void setKeywordEntity(KeywordEntity keywordEntity) {
		this.keywordEntity = keywordEntity;
	}

	public CopyrightEntity getCopyrightEntity() {
		return copyrightEntity;
	}

	public void setCopyrightEntity(CopyrightEntity copyrightEntity) {
		this.copyrightEntity = copyrightEntity;
	}

	@Override
	public String toString() {
		return "TagsEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(msid != 0 ? "msid=" + msid + "," : "") +
			(kid != 0 ? "kid=" + kid + "," : "") +
			(keywordEntity != null ? " keywordEntity=" + keywordEntity + "," : "") +
			(copyrightEntity != null ? " copyrightEntity=" + copyrightEntity + "," : "") +
			"}";
	}

}