package com.icfp1.entity;

import java.io.Serializable;

public class AuthorshipEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int authID;

	private int instID;

	private int paperID;

	private int authOrder;

	private PapersEntity papersEntity;

	private InstEntity instEntity;

	private AuthorsEntity authorsEntity;

	public int getAuthID() {
		return authID;
	}

	public void setAuthID(int authID) {
		this.authID = authID;
	}

	public int getInstID() {
		return instID;
	}

	public void setInstID(int instID) {
		this.instID = instID;
	}

	public int getPaperID() {
		return paperID;
	}

	public void setPaperID(int paperID) {
		this.paperID = paperID;
	}

	public int getAuthOrder() {
		return authOrder;
	}

	public void setAuthOrder(int authOrder) {
		this.authOrder = authOrder;
	}

	public PapersEntity getPapersEntity() {
		return papersEntity;
	}

	public void setPapersEntity(PapersEntity papersEntity) {
		this.papersEntity = papersEntity;
	}

	public InstEntity getInstEntity() {
		return instEntity;
	}

	public void setInstEntity(InstEntity instEntity) {
		this.instEntity = instEntity;
	}

	public AuthorsEntity getAuthorsEntity() {
		return authorsEntity;
	}

	public void setAuthorsEntity(AuthorsEntity authorsEntity) {
		this.authorsEntity = authorsEntity;
	}

	@Override
	public String toString() {
		return "AuthorshipEntity{" +
			(authID != 0 ? "authID=" + authID + "," : "") +
			(instID != 0 ? "instID=" + instID + "," : "") +
			(paperID != 0 ? "paperID=" + paperID + "," : "") +
			(authOrder != 0 ? "authOrder=" + authOrder + "," : "") +
			(papersEntity != null ? " papersEntity=" + papersEntity + "," : "") +
			(instEntity != null ? " instEntity=" + instEntity + "," : "") +
			(authorsEntity != null ? " authorsEntity=" + authorsEntity + "," : "") +
			"}";
	}

}