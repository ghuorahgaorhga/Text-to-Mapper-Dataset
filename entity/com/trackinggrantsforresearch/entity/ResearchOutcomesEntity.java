package com.trackinggrantsforresearch.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ResearchOutcomesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String outcomeCode;

	private String outcomeDescription;

	private ArrayList<ProjectOutcomesEntity> projectOutcomesList;

	public String getOutcomeCode() {
		return outcomeCode;
	}

	public void setOutcomeCode(String outcomeCode) {
		this.outcomeCode = outcomeCode;
	}

	public String getOutcomeDescription() {
		return outcomeDescription;
	}

	public void setOutcomeDescription(String outcomeDescription) {
		this.outcomeDescription = outcomeDescription;
	}

	public ArrayList<ProjectOutcomesEntity> getProjectOutcomesList() {
		return projectOutcomesList;
	}

	public void setProjectOutcomesList(ArrayList<ProjectOutcomesEntity> projectOutcomesList) {
		this.projectOutcomesList = projectOutcomesList;
	}

	@Override
	public String toString() {
		return "ResearchOutcomesEntity{" +
			(outcomeCode != null ? " outcomeCode=" + outcomeCode + "," : "") +
			(outcomeDescription != null ? " outcomeDescription=" + outcomeDescription + "," : "") +
			(projectOutcomesList != null ? " projectOutcomesList=" + projectOutcomesList + "," : "") +
			"}";
	}

}