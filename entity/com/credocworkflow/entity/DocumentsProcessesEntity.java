package com.credocworkflow.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DocumentsProcessesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentId;

	private int processId;

	private String processOutcomeCode;

	private String processStatusCode;

	private ArrayList<StaffInProcessesEntity> staffInProcessesList;

	public int getDocumentId() {
		return documentId;
	}

	public void setDocumentId(int documentId) {
		this.documentId = documentId;
	}

	public int getProcessId() {
		return processId;
	}

	public void setProcessId(int processId) {
		this.processId = processId;
	}

	public String getProcessOutcomeCode() {
		return processOutcomeCode;
	}

	public void setProcessOutcomeCode(String processOutcomeCode) {
		this.processOutcomeCode = processOutcomeCode;
	}

	public String getProcessStatusCode() {
		return processStatusCode;
	}

	public void setProcessStatusCode(String processStatusCode) {
		this.processStatusCode = processStatusCode;
	}

	public ArrayList<StaffInProcessesEntity> getStaffInProcessesList() {
		return staffInProcessesList;
	}

	public void setStaffInProcessesList(ArrayList<StaffInProcessesEntity> staffInProcessesList) {
		this.staffInProcessesList = staffInProcessesList;
	}

	@Override
	public String toString() {
		return "DocumentsProcessesEntity{" +
			(documentId != 0 ? "documentId=" + documentId + "," : "") +
			(processId != 0 ? "processId=" + processId + "," : "") +
			(processOutcomeCode != null ? " processOutcomeCode=" + processOutcomeCode + "," : "") +
			(processStatusCode != null ? " processStatusCode=" + processStatusCode + "," : "") +
			(staffInProcessesList != null ? " staffInProcessesList=" + staffInProcessesList + "," : "") +
			"}";
	}

}