package com.academic.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PublicationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String abstrct;

	private String cid;

	private int citationNum;

	private int jid;

	private int pid;

	private int referenceNum;

	private String title;

	private int year;

	private ConferenceEntity conferenceEntity;

	private JournalEntity journalEntity;

	private ArrayList<DomainEntity> domainList;

	private ArrayList<KeywordEntity> keywordList;

	private ArrayList<AuthorEntity> authorList;

	private ArrayList<PublicationEntity> publicationList;

	public String getAbstrct() {
		return abstrct;
	}

	public void setAbstrct(String abstrct) {
		this.abstrct = abstrct;
	}

	public String getCid() {
		return cid;
	}

	public void setCid(String cid) {
		this.cid = cid;
	}

	public int getCitationNum() {
		return citationNum;
	}

	public void setCitationNum(int citationNum) {
		this.citationNum = citationNum;
	}

	public int getJid() {
		return jid;
	}

	public void setJid(int jid) {
		this.jid = jid;
	}

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public int getReferenceNum() {
		return referenceNum;
	}

	public void setReferenceNum(int referenceNum) {
		this.referenceNum = referenceNum;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public ConferenceEntity getConferenceEntity() {
		return conferenceEntity;
	}

	public void setConferenceEntity(ConferenceEntity conferenceEntity) {
		this.conferenceEntity = conferenceEntity;
	}

	public JournalEntity getJournalEntity() {
		return journalEntity;
	}

	public void setJournalEntity(JournalEntity journalEntity) {
		this.journalEntity = journalEntity;
	}

	public ArrayList<DomainEntity> getDomainList() {
		return domainList;
	}

	public void setDomainList(ArrayList<DomainEntity> domainList) {
		this.domainList = domainList;
	}

	public ArrayList<KeywordEntity> getKeywordList() {
		return keywordList;
	}

	public void setKeywordList(ArrayList<KeywordEntity> keywordList) {
		this.keywordList = keywordList;
	}

	public ArrayList<AuthorEntity> getAuthorList() {
		return authorList;
	}

	public void setAuthorList(ArrayList<AuthorEntity> authorList) {
		this.authorList = authorList;
	}

	public ArrayList<PublicationEntity> getPublicationList() {
		return publicationList;
	}

	public void setPublicationList(ArrayList<PublicationEntity> publicationList) {
		this.publicationList = publicationList;
	}

	@Override
	public String toString() {
		return "PublicationEntity{" +
			(abstrct != null ? " abstrct=" + abstrct + "," : "") +
			(cid != null ? " cid=" + cid + "," : "") +
			(citationNum != 0 ? "citationNum=" + citationNum + "," : "") +
			(jid != 0 ? "jid=" + jid + "," : "") +
			(pid != 0 ? "pid=" + pid + "," : "") +
			(referenceNum != 0 ? "referenceNum=" + referenceNum + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(conferenceEntity != null ? " conferenceEntity=" + conferenceEntity + "," : "") +
			(journalEntity != null ? " journalEntity=" + journalEntity + "," : "") +
			(domainList != null ? " domainList=" + domainList + "," : "") +
			(keywordList != null ? " keywordList=" + keywordList + "," : "") +
			(authorList != null ? " authorList=" + authorList + "," : "") +
			(publicationList != null ? " publicationList=" + publicationList + "," : "") +
			"}";
	}

}