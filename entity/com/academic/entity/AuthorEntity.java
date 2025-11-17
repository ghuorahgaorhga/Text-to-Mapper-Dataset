package com.academic.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AuthorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int aid;

	private String homepage;

	private String name;

	private int oid;

	private ArrayList<DomainEntity> domainList;

	private ArrayList<PublicationEntity> publicationList;

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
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

	public int getOid() {
		return oid;
	}

	public void setOid(int oid) {
		this.oid = oid;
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
		return "AuthorEntity{" +
			(aid != 0 ? "aid=" + aid + "," : "") +
			(homepage != null ? " homepage=" + homepage + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(oid != 0 ? "oid=" + oid + "," : "") +
			(domainList != null ? " domainList=" + domainList + "," : "") +
			(publicationList != null ? " publicationList=" + publicationList + "," : "") +
			"}";
	}

}