package com.workshoppaper.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class SubmissionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int submissionId;

	private Double scores;

	private String author;

	private String college;

	private ArrayList<AcceptanceEntity> acceptanceList;

	public int getSubmissionId() {
		return submissionId;
	}

	public void setSubmissionId(int submissionId) {
		this.submissionId = submissionId;
	}

	public Double getScores() {
		return scores;
	}

	public void setScores(Double scores) {
		this.scores = scores;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getCollege() {
		return college;
	}

	public void setCollege(String college) {
		this.college = college;
	}

	public ArrayList<AcceptanceEntity> getAcceptanceList() {
		return acceptanceList;
	}

	public void setAcceptanceList(ArrayList<AcceptanceEntity> acceptanceList) {
		this.acceptanceList = acceptanceList;
	}

	@Override
	public String toString() {
		return "SubmissionEntity{" +
			(submissionId != 0 ? "submissionId=" + submissionId + "," : "") +
			(scores != null ? " scores=" + scores + "," : "") +
			(author != null ? " author=" + author + "," : "") +
			(college != null ? " college=" + college + "," : "") +
			(acceptanceList != null ? " acceptanceList=" + acceptanceList + "," : "") +
			"}";
	}

}