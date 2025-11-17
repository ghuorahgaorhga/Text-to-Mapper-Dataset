package com.academic.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class KeywordEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String keyword;

	private int kid;

	private ArrayList<DomainEntity> domainList;

	private ArrayList<PublicationEntity> publicationList;

	public String getKeyword() {
		return keyword;
	}

	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}

	public int getKid() {
		return kid;
	}

	public void setKid(int kid) {
		this.kid = kid;
	}

	public ArrayList<DomainEntity> getDomainList() {
		return domainList;
	}

	public void setDomainList(ArrayList<DomainEntity> domainList) {
		this.domainList = domainList;
	}

	public ArrayList<PublicationEntity> getPublicationList() {
		return publicationList;
	}

	public void setPublicationList(ArrayList<PublicationEntity> publicationList) {
		this.publicationList = publicationList;
	}

	@Override
	public String toString() {
		return "KeywordEntity{" +
			(keyword != null ? " keyword=" + keyword + "," : "") +
			(kid != 0 ? "kid=" + kid + "," : "") +
			(domainList != null ? " domainList=" + domainList + "," : "") +
			(publicationList != null ? " publicationList=" + publicationList + "," : "") +
			"}";
	}

}