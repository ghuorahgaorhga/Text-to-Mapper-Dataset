package com.academic.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DomainEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int did;

	private String name;

	private ArrayList<AuthorEntity> authorList;

	private ArrayList<ConferenceEntity> conferenceList;

	private ArrayList<JournalEntity> journalList;

	private ArrayList<KeywordEntity> keywordList;

	private ArrayList<PublicationEntity> publicationList;

	public int getDid() {
		return did;
	}

	public void setDid(int did) {
		this.did = did;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<AuthorEntity> getAuthorList() {
		return authorList;
	}

	public void setAuthorList(ArrayList<AuthorEntity> authorList) {
		this.authorList = authorList;
	}

	public ArrayList<ConferenceEntity> getConferenceList() {
		return conferenceList;
	}

	public void setConferenceList(ArrayList<ConferenceEntity> conferenceList) {
		this.conferenceList = conferenceList;
	}

	public ArrayList<JournalEntity> getJournalList() {
		return journalList;
	}

	public void setJournalList(ArrayList<JournalEntity> journalList) {
		this.journalList = journalList;
	}

	public ArrayList<KeywordEntity> getKeywordList() {
		return keywordList;
	}

	public void setKeywordList(ArrayList<KeywordEntity> keywordList) {
		this.keywordList = keywordList;
	}

	public ArrayList<PublicationEntity> getPublicationList() {
		return publicationList;
	}

	public void setPublicationList(ArrayList<PublicationEntity> publicationList) {
		this.publicationList = publicationList;
	}

	@Override
	public String toString() {
		return "DomainEntity{" +
			(did != 0 ? "did=" + did + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(authorList != null ? " authorList=" + authorList + "," : "") +
			(conferenceList != null ? " conferenceList=" + conferenceList + "," : "") +
			(journalList != null ? " journalList=" + journalList + "," : "") +
			(keywordList != null ? " keywordList=" + keywordList + "," : "") +
			(publicationList != null ? " publicationList=" + publicationList + "," : "") +
			"}";
	}

}