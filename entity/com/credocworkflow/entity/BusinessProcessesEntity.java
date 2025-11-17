package com.credocworkflow.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BusinessProcessesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int processId;

	private int nextProcessId;

	private String processName;

	private String processDescription;

	private String otherDetails;

	private ArrayList<ProcessStatusEntity> processStatusList;

	private ArrayList<ProcessOutcomesEntity> processOutcomesList;

	private ArrayList<DocumentsEntity> documentsList;

	public int getProcessId() {
		return processId;
	}

	public void setProcessId(int processId) {
		this.processId = processId;
	}

	public int getNextProcessId() {
		return nextProcessId;
	}

	public void setNextProcessId(int nextProcessId) {
		this.nextProcessId = nextProcessId;
	}

	public String getProcessName() {
		return processName;
	}

	public void setProcessName(String processName) {
		this.processName = processName;
	}

	public String getProcessDescription() {
		return processDescription;
	}

	public void setProcessDescription(String processDescription) {
		this.processDescription = processDescription;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ArrayList<ProcessStatusEntity> getProcessStatusList() {
		return processStatusList;
	}

	public void setProcessStatusList(ArrayList<ProcessStatusEntity> processStatusList) {
		this.processStatusList = processStatusList;
	}

	public ArrayList<ProcessOutcomesEntity> getProcessOutcomesList() {
		return processOutcomesList;
	}

	public void setProcessOutcomesList(ArrayList<ProcessOutcomesEntity> processOutcomesList) {
		this.processOutcomesList = processOutcomesList;
	}

	public ArrayList<DocumentsEntity> getDocumentsList() {
		return documentsList;
	}

	public void setDocumentsList(ArrayList<DocumentsEntity> documentsList) {
		this.documentsList = documentsList;
	}

	@Override
	public String toString() {
		return "BusinessProcessesEntity{" +
			(processId != 0 ? "processId=" + processId + "," : "") +
			(nextProcessId != 0 ? "nextProcessId=" + nextProcessId + "," : "") +
			(processName != null ? " processName=" + processName + "," : "") +
			(processDescription != null ? " processDescription=" + processDescription + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(processStatusList != null ? " processStatusList=" + processStatusList + "," : "") +
			(processOutcomesList != null ? " processOutcomesList=" + processOutcomesList + "," : "") +
			(documentsList != null ? " documentsList=" + documentsList + "," : "") +
			"}";
	}

}