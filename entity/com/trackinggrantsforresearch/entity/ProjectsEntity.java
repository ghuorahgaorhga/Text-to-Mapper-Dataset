package com.trackinggrantsforresearch.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProjectsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int projectId;

	private int organisationId;

	private String projectDetails;

	private ArrayList<ProjectOutcomesEntity> projectOutcomesList;

	private ArrayList<ProjectStaffEntity> projectStaffList;

	private OrganisationsEntity organisationsEntity;

	private TasksEntity tasksEntity;

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public int getOrganisationId() {
		return organisationId;
	}

	public void setOrganisationId(int organisationId) {
		this.organisationId = organisationId;
	}

	public String getProjectDetails() {
		return projectDetails;
	}

	public void setProjectDetails(String projectDetails) {
		this.projectDetails = projectDetails;
	}

	public ArrayList<ProjectOutcomesEntity> getProjectOutcomesList() {
		return projectOutcomesList;
	}

	public void setProjectOutcomesList(ArrayList<ProjectOutcomesEntity> projectOutcomesList) {
		this.projectOutcomesList = projectOutcomesList;
	}

	public ArrayList<ProjectStaffEntity> getProjectStaffList() {
		return projectStaffList;
	}

	public void setProjectStaffList(ArrayList<ProjectStaffEntity> projectStaffList) {
		this.projectStaffList = projectStaffList;
	}

	public OrganisationsEntity getOrganisationsEntity() {
		return organisationsEntity;
	}

	public void setOrganisationsEntity(OrganisationsEntity organisationsEntity) {
		this.organisationsEntity = organisationsEntity;
	}

	public TasksEntity getTasksEntity() {
		return tasksEntity;
	}

	public void setTasksEntity(TasksEntity tasksEntity) {
		this.tasksEntity = tasksEntity;
	}

	@Override
	public String toString() {
		return "ProjectsEntity{" +
			(projectId != 0 ? "projectId=" + projectId + "," : "") +
			(organisationId != 0 ? "organisationId=" + organisationId + "," : "") +
			(projectDetails != null ? " projectDetails=" + projectDetails + "," : "") +
			(projectOutcomesList != null ? " projectOutcomesList=" + projectOutcomesList + "," : "") +
			(projectStaffList != null ? " projectStaffList=" + projectStaffList + "," : "") +
			(organisationsEntity != null ? " organisationsEntity=" + organisationsEntity + "," : "") +
			(tasksEntity != null ? " tasksEntity=" + tasksEntity + "," : "") +
			"}";
	}

}