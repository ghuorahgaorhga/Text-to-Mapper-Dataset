package com.scholar.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class KeyphraseEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int keyphraseId;

	private String keyphraseName;

	private ArrayList<PaperEntity> paperList;

	public int getKeyphraseId() {
		return keyphraseId;
	}

	public void setKeyphraseId(int keyphraseId) {
		this.keyphraseId = keyphraseId;
	}

	public String getKeyphraseName() {
		return keyphraseName;
	}

	public void setKeyphraseName(String keyphraseName) {
		this.keyphraseName = keyphraseName;
	}

	public ArrayList<PaperEntity> getPaperList() {
		return paperList;
	}

	public void setPaperList(ArrayList<PaperEntity> paperList) {
		this.paperList = paperList;
	}

	@Override
	public String toString() {
		return "KeyphraseEntity{" +
			(keyphraseId != 0 ? "keyphraseId=" + keyphraseId + "," : "") +
			(keyphraseName != null ? " keyphraseName=" + keyphraseName + "," : "") +
			(paperList != null ? " paperList=" + paperList + "," : "") +
			"}";
	}

}