package com.journalcommittee.entity;

import java.io.Serializable;

public class JournalCommitteeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int editorId;

	private int journalId;

	private String workType;

	private JournalEntity journalEntity;

	private EditorEntity editorEntity;

	public int getEditorId() {
		return editorId;
	}

	public void setEditorId(int editorId) {
		this.editorId = editorId;
	}

	public int getJournalId() {
		return journalId;
	}

	public void setJournalId(int journalId) {
		this.journalId = journalId;
	}

	public String getWorkType() {
		return workType;
	}

	public void setWorkType(String workType) {
		this.workType = workType;
	}

	public JournalEntity getJournalEntity() {
		return journalEntity;
	}

	public void setJournalEntity(JournalEntity journalEntity) {
		this.journalEntity = journalEntity;
	}

	public EditorEntity getEditorEntity() {
		return editorEntity;
	}

	public void setEditorEntity(EditorEntity editorEntity) {
		this.editorEntity = editorEntity;
	}

	@Override
	public String toString() {
		return "JournalCommitteeEntity{" +
			(editorId != 0 ? "editorId=" + editorId + "," : "") +
			(journalId != 0 ? "journalId=" + journalId + "," : "") +
			(workType != null ? " workType=" + workType + "," : "") +
			(journalEntity != null ? " journalEntity=" + journalEntity + "," : "") +
			(editorEntity != null ? " editorEntity=" + editorEntity + "," : "") +
			"}";
	}

}