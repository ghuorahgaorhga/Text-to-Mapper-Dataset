package com.scholar.entity;

import java.io.Serializable;

public class PaperkeyphraseEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int paperId;

	private int keyphraseId;

	public int getPaperId() {
		return paperId;
	}

	public void setPaperId(int paperId) {
		this.paperId = paperId;
	}

	public int getKeyphraseId() {
		return keyphraseId;
	}

	public void setKeyphraseId(int keyphraseId) {
		this.keyphraseId = keyphraseId;
	}

	@Override
	public String toString() {
		return "PaperkeyphraseEntity{" +
			(paperId != 0 ? "paperId=" + paperId + "," : "") +
			(keyphraseId != 0 ? "keyphraseId=" + keyphraseId + "," : "") +
			"}";
	}

}