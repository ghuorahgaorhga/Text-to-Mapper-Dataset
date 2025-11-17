package com.credocworkflow.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProcessOutcomesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String processOutcomeCode;

	private String processOutcomeDescription;

	private ArrayList<ProcessStatusEntity> processStatusList;

	private ArrayList<BusinessProcessesEntity> businessProcessesList;

	private ArrayList<DocumentsEntity> documentsList;

	public String getProcessOutcomeCode() {
		return processOutcomeCode;
	}

	public void setProcessOutcomeCode(String processOutcomeCode) {
		this.processOutcomeCode = processOutcomeCode;
	}

	public String getProcessOutcomeDescription() {
		return processOutcomeDescription;
	}

	public void setProcessOutcomeDescription(String processOutcomeDescription) {
		this.processOutcomeDescription = processOutcomeDescription;
	}

	public ArrayList<ProcessStatusEntity> getProcessStatusList() {
		return processStatusList;
	}

	public void setProcessStatusList(ArrayList<ProcessStatusEntity> processStatusList) {
		this.processStatusList = processStatusList;
	}

	public ArrayList<BusinessProcessesEntity> getBusinessProcessesList() {
		return businessProcessesList;
	}

	public void setBusinessProcessesList(ArrayList<BusinessProcessesEntity> businessProcessesList) {
		this.businessProcessesList = businessProcessesList;
	}

	public ArrayList<DocumentsEntity> getDocumentsList() {
		return documentsList;
	}

	public void setDocumentsList(ArrayList<DocumentsEntity> documentsList) {
		this.documentsList = documentsList;
	}

	@Override
	public String toString() {
		return "ProcessOutcomesEntity{" +
			(processOutcomeCode != null ? " processOutcomeCode=" + processOutcomeCode + "," : "") +
			(processOutcomeDescription != null ? " processOutcomeDescription=" + processOutcomeDescription + "," : "") +
			(processStatusList != null ? " processStatusList=" + processStatusList + "," : "") +
			(businessProcessesList != null ? " businessProcessesList=" + businessProcessesList + "," : "") +
			(documentsList != null ? " documentsList=" + documentsList + "," : "") +
			"}";
	}

}