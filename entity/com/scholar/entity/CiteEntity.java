package com.scholar.entity;

import java.io.Serializable;

public class CiteEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int citingPaperId;

	private int citedPaperId;

	public int getCitingPaperId() {
		return citingPaperId;
	}

	public void setCitingPaperId(int citingPaperId) {
		this.citingPaperId = citingPaperId;
	}

	public int getCitedPaperId() {
		return citedPaperId;
	}

	public void setCitedPaperId(int citedPaperId) {
		this.citedPaperId = citedPaperId;
	}

	@Override
	public String toString() {
		return "CiteEntity{" +
			(citingPaperId != 0 ? "citingPaperId=" + citingPaperId + "," : "") +
			(citedPaperId != 0 ? "citedPaperId=" + citedPaperId + "," : "") +
			"}";
	}

}