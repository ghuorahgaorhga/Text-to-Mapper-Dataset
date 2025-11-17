package com.academic.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ConferenceEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int cid;

	private String homepage;

	private String name;

	private ArrayList<DomainEntity> domainList;

	private ArrayList<PublicationEntity> publicationList;

	public int getCid() {
		return cid;
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public String getHomepage() {
		return homepage;
	}

	public void setHomepage(String homepage) {
		this.homepage = homepage;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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
		return "ConferenceEntity{" +
			(cid != 0 ? "cid=" + cid + "," : "") +
			(homepage != null ? " homepage=" + homepage + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(domainList != null ? " domainList=" + domainList + "," : "") +
			(publicationList != null ? " publicationList=" + publicationList + "," : "") +
			"}";
	}

}