package com.trackinggrantsforresearch.entity;

import java.io.Serializable;

public class ProjectOutcomesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int projectId;

	private String outcomeCode;

	private String outcomeDetails;

	private ResearchOutcomesEntity researchOutcomesEntity;

	private ProjectsEntity projectsEntity;

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public String getOutcomeCode() {
		return outcomeCode;
	}

	public void setOutcomeCode(String outcomeCode) {
		this.outcomeCode = outcomeCode;
	}

	public String getOutcomeDetails() {
		return outcomeDetails;
	}

	public void setOutcomeDetails(String outcomeDetails) {
		this.outcomeDetails = outcomeDetails;
	}

	public ResearchOutcomesEntity getResearchOutcomesEntity() {
		return researchOutcomesEntity;
	}

	public void setResearchOutcomesEntity(ResearchOutcomesEntity researchOutcomesEntity) {
		this.researchOutcomesEntity = researchOutcomesEntity;
	}

	public ProjectsEntity getProjectsEntity() {
		return projectsEntity;
	}

	public void setProjectsEntity(ProjectsEntity projectsEntity) {
		this.projectsEntity = projectsEntity;
	}

	@Override
	public String toString() {
		return "ProjectOutcomesEntity{" +
			(projectId != 0 ? "projectId=" + projectId + "," : "") +
			(outcomeCode != null ? " outcomeCode=" + outcomeCode + "," : "") +
			(outcomeDetails != null ? " outcomeDetails=" + outcomeDetails + "," : "") +
			(researchOutcomesEntity != null ? " researchOutcomesEntity=" + researchOutcomesEntity + "," : "") +
			(projectsEntity != null ? " projectsEntity=" + projectsEntity + "," : "") +
			"}";
	}

}