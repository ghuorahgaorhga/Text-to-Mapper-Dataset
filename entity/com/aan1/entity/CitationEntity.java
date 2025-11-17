package com.aan1.entity;

import java.io.Serializable;

public class CitationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String paperId;

	private String citedPaperId;

	public String getPaperId() {
		return paperId;
	}

	public void setPaperId(String paperId) {
		this.paperId = paperId;
	}

	public String getCitedPaperId() {
		return citedPaperId;
	}

	public void setCitedPaperId(String citedPaperId) {
		this.citedPaperId = citedPaperId;
	}

	@Override
	public String toString() {
		return "CitationEntity{" +
			(paperId != null ? " paperId=" + paperId + "," : "") +
			(citedPaperId != null ? " citedPaperId=" + citedPaperId + "," : "") +
			"}";
	}

}