package com.aan1.entity;

import java.io.Serializable;

public class AuthorListEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String paperId;

	private int authorId;

	private int affiliationId;

	public String getPaperId() {
		return paperId;
	}

	public void setPaperId(String paperId) {
		this.paperId = paperId;
	}

	public int getAuthorId() {
		return authorId;
	}

	public void setAuthorId(int authorId) {
		this.authorId = authorId;
	}

	public int getAffiliationId() {
		return affiliationId;
	}

	public void setAffiliationId(int affiliationId) {
		this.affiliationId = affiliationId;
	}

	@Override
	public String toString() {
		return "AuthorListEntity{" +
			(paperId != null ? " paperId=" + paperId + "," : "") +
			(authorId != 0 ? "authorId=" + authorId + "," : "") +
			(affiliationId != 0 ? "affiliationId=" + affiliationId + "," : "") +
			"}";
	}

}