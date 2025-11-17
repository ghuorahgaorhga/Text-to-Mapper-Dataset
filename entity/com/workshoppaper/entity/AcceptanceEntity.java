package com.workshoppaper.entity;

import java.io.Serializable;

public class AcceptanceEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int submissionId;

	private int workshopId;

	private String result;

	private WorkshopEntity workshopEntity;

	private SubmissionEntity submissionEntity;

	public int getSubmissionId() {
		return submissionId;
	}

	public void setSubmissionId(int submissionId) {
		this.submissionId = submissionId;
	}

	public int getWorkshopId() {
		return workshopId;
	}

	public void setWorkshopId(int workshopId) {
		this.workshopId = workshopId;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public WorkshopEntity getWorkshopEntity() {
		return workshopEntity;
	}

	public void setWorkshopEntity(WorkshopEntity workshopEntity) {
		this.workshopEntity = workshopEntity;
	}

	public SubmissionEntity getSubmissionEntity() {
		return submissionEntity;
	}

	public void setSubmissionEntity(SubmissionEntity submissionEntity) {
		this.submissionEntity = submissionEntity;
	}

	@Override
	public String toString() {
		return "AcceptanceEntity{" +
			(submissionId != 0 ? "submissionId=" + submissionId + "," : "") +
			(workshopId != 0 ? "workshopId=" + workshopId + "," : "") +
			(result != null ? " result=" + result + "," : "") +
			(workshopEntity != null ? " workshopEntity=" + workshopEntity + "," : "") +
			(submissionEntity != null ? " submissionEntity=" + submissionEntity + "," : "") +
			"}";
	}

}