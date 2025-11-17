package com.credocsandepenses.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProjectsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int projectId;

	private String projectDetails;

	private ArrayList<DocumentsEntity> documentsList;

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public String getProjectDetails() {
		return projectDetails;
	}

	public void setProjectDetails(String projectDetails) {
		this.projectDetails = projectDetails;
	}

	public ArrayList<DocumentsEntity> getDocumentsList() {
		return documentsList;
	}

	public void setDocumentsList(ArrayList<DocumentsEntity> documentsList) {
		this.documentsList = documentsList;
	}

	@Override
	public String toString() {
		return "ProjectsEntity{" +
			(projectId != 0 ? "projectId=" + projectId + "," : "") +
			(projectDetails != null ? " projectDetails=" + projectDetails + "," : "") +
			(documentsList != null ? " documentsList=" + documentsList + "," : "") +
			"}";
	}

}