package com.academic.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class JournalEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String homepage;

	private int jid;

	private String name;

	private ArrayList<DomainEntity> domainList;

	private ArrayList<PublicationEntity> publicationList;

	public String getHomepage() {
		return homepage;
	}

	public void setHomepage(String homepage) {
		this.homepage = homepage;
	}

	public int getJid() {
		return jid;
	}

	public void setJid(int jid) {
		this.jid = jid;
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
		return "JournalEntity{" +
			(homepage != null ? " homepage=" + homepage + "," : "") +
			(jid != 0 ? "jid=" + jid + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(domainList != null ? " domainList=" + domainList + "," : "") +
			(publicationList != null ? " publicationList=" + publicationList + "," : "") +
			"}";
	}

}