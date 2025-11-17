package com.trackinggrantsforresearch.entity;

import java.io.Serializable;

public class TasksEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int taskId;

	private int projectId;

	private String taskDetails;

	private String egAgreeObjectives;

	private ProjectsEntity projectsEntity;

	public int getTaskId() {
		return taskId;
	}

	public void setTaskId(int taskId) {
		this.taskId = taskId;
	}

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public String getTaskDetails() {
		return taskDetails;
	}

	public void setTaskDetails(String taskDetails) {
		this.taskDetails = taskDetails;
	}

	public String getEgAgreeObjectives() {
		return egAgreeObjectives;
	}

	public void setEgAgreeObjectives(String egAgreeObjectives) {
		this.egAgreeObjectives = egAgreeObjectives;
	}

	public ProjectsEntity getProjectsEntity() {
		return projectsEntity;
	}

	public void setProjectsEntity(ProjectsEntity projectsEntity) {
		this.projectsEntity = projectsEntity;
	}

	@Override
	public String toString() {
		return "TasksEntity{" +
			(taskId != 0 ? "taskId=" + taskId + "," : "") +
			(projectId != 0 ? "projectId=" + projectId + "," : "") +
			(taskDetails != null ? " taskDetails=" + taskDetails + "," : "") +
			(egAgreeObjectives != null ? " egAgreeObjectives=" + egAgreeObjectives + "," : "") +
			(projectsEntity != null ? " projectsEntity=" + projectsEntity + "," : "") +
			"}";
	}

}