package com.concertsinger.entity;

import java.io.Serializable;

public class SingerInConcertEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int concertId;

	private String singerId;

	public int getConcertId() {
		return concertId;
	}

	public void setConcertId(int concertId) {
		this.concertId = concertId;
	}

	public String getSingerId() {
		return singerId;
	}

	public void setSingerId(String singerId) {
		this.singerId = singerId;
	}

	@Override
	public String toString() {
		return "SingerInConcertEntity{" +
			(concertId != 0 ? "concertId=" + concertId + "," : "") +
			(singerId != null ? " singerId=" + singerId + "," : "") +
			"}";
	}

}