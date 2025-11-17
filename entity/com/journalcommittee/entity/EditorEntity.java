package com.journalcommittee.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class EditorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int editorId;

	private String name;

	private Double age;

	private ArrayList<JournalCommitteeEntity> journalCommitteeList;

	public int getEditorId() {
		return editorId;
	}

	public void setEditorId(int editorId) {
		this.editorId = editorId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getAge() {
		return age;
	}

	public void setAge(Double age) {
		this.age = age;
	}

	public ArrayList<JournalCommitteeEntity> getJournalCommitteeList() {
		return journalCommitteeList;
	}

	public void setJournalCommitteeList(ArrayList<JournalCommitteeEntity> journalCommitteeList) {
		this.journalCommitteeList = journalCommitteeList;
	}

	@Override
	public String toString() {
		return "EditorEntity{" +
			(editorId != 0 ? "editorId=" + editorId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(age != null ? " age=" + age + "," : "") +
			(journalCommitteeList != null ? " journalCommitteeList=" + journalCommitteeList + "," : "") +
			"}";
	}

}