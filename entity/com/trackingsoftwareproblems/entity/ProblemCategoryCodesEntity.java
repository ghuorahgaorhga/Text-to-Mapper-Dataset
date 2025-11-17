package com.trackingsoftwareproblems.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProblemCategoryCodesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String problemCategoryCode;

	private String problemCategoryDescription;

	private ArrayList<ProblemLogEntity> problemLogList;

	public String getProblemCategoryCode() {
		return problemCategoryCode;
	}

	public void setProblemCategoryCode(String problemCategoryCode) {
		this.problemCategoryCode = problemCategoryCode;
	}

	public String getProblemCategoryDescription() {
		return problemCategoryDescription;
	}

	public void setProblemCategoryDescription(String problemCategoryDescription) {
		this.problemCategoryDescription = problemCategoryDescription;
	}

	public ArrayList<ProblemLogEntity> getProblemLogList() {
		return problemLogList;
	}

	public void setProblemLogList(ArrayList<ProblemLogEntity> problemLogList) {
		this.problemLogList = problemLogList;
	}

	@Override
	public String toString() {
		return "ProblemCategoryCodesEntity{" +
			(problemCategoryCode != null ? " problemCategoryCode=" + problemCategoryCode + "," : "") +
			(problemCategoryDescription != null ? " problemCategoryDescription=" + problemCategoryDescription + "," : "") +
			(problemLogList != null ? " problemLogList=" + problemLogList + "," : "") +
			"}";
	}

}