package com.trackingsoftwareproblems.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProblemStatusCodesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String problemStatusCode;

	private String problemStatusDescription;

	private ArrayList<ProblemLogEntity> problemLogList;

	public String getProblemStatusCode() {
		return problemStatusCode;
	}

	public void setProblemStatusCode(String problemStatusCode) {
		this.problemStatusCode = problemStatusCode;
	}

	public String getProblemStatusDescription() {
		return problemStatusDescription;
	}

	public void setProblemStatusDescription(String problemStatusDescription) {
		this.problemStatusDescription = problemStatusDescription;
	}

	public ArrayList<ProblemLogEntity> getProblemLogList() {
		return problemLogList;
	}

	public void setProblemLogList(ArrayList<ProblemLogEntity> problemLogList) {
		this.problemLogList = problemLogList;
	}

	@Override
	public String toString() {
		return "ProblemStatusCodesEntity{" +
			(problemStatusCode != null ? " problemStatusCode=" + problemStatusCode + "," : "") +
			(problemStatusDescription != null ? " problemStatusDescription=" + problemStatusDescription + "," : "") +
			(problemLogList != null ? " problemLogList=" + problemLogList + "," : "") +
			"}";
	}

}