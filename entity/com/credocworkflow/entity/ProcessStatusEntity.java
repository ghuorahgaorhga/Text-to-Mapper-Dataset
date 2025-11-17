package com.credocworkflow.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProcessStatusEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String processStatusCode;

	private String processStatusDescription;

	private ArrayList<ProcessOutcomesEntity> processOutcomesList;

	private ArrayList<BusinessProcessesEntity> businessProcessesList;

	private ArrayList<DocumentsEntity> documentsList;

	public String getProcessStatusCode() {
		return processStatusCode;
	}

	public void setProcessStatusCode(String processStatusCode) {
		this.processStatusCode = processStatusCode;
	}

	public String getProcessStatusDescription() {
		return processStatusDescription;
	}

	public void setProcessStatusDescription(String processStatusDescription) {
		this.processStatusDescription = processStatusDescription;
	}

	public ArrayList<ProcessOutcomesEntity> getProcessOutcomesList() {
		return processOutcomesList;
	}

	public void setProcessOutcomesList(ArrayList<ProcessOutcomesEntity> processOutcomesList) {
		this.processOutcomesList = processOutcomesList;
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
		return "ProcessStatusEntity{" +
			(processStatusCode != null ? " processStatusCode=" + processStatusCode + "," : "") +
			(processStatusDescription != null ? " processStatusDescription=" + processStatusDescription + "," : "") +
			(processOutcomesList != null ? " processOutcomesList=" + processOutcomesList + "," : "") +
			(businessProcessesList != null ? " businessProcessesList=" + businessProcessesList + "," : "") +
			(documentsList != null ? " documentsList=" + documentsList + "," : "") +
			"}";
	}

}