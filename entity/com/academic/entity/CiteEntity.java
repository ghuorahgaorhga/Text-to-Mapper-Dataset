package com.academic.entity;

import java.io.Serializable;

public class CiteEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int cited;

	private int citing;

	public int getCited() {
		return cited;
	}

	public void setCited(int cited) {
		this.cited = cited;
	}

	public int getCiting() {
		return citing;
	}

	public void setCiting(int citing) {
		this.citing = citing;
	}

	@Override
	public String toString() {
		return "CiteEntity{" +
			(cited != 0 ? "cited=" + cited + "," : "") +
			(citing != 0 ? "citing=" + citing + "," : "") +
			"}";
	}

}