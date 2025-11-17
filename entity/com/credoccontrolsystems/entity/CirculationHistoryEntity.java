package com.credoccontrolsystems.entity;

import java.io.Serializable;

public class CirculationHistoryEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentId;

	private int draftNumber;

	private int copyNumber;

	private int employeeId;

	public int getDocumentId() {
		return documentId;
	}

	public void setDocumentId(int documentId) {
		this.documentId = documentId;
	}

	public int getDraftNumber() {
		return draftNumber;
	}

	public void setDraftNumber(int draftNumber) {
		this.draftNumber = draftNumber;
	}

	public int getCopyNumber() {
		return copyNumber;
	}

	public void setCopyNumber(int copyNumber) {
		this.copyNumber = copyNumber;
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	@Override
	public String toString() {
		return "CirculationHistoryEntity{" +
			(documentId != 0 ? "documentId=" + documentId + "," : "") +
			(draftNumber != 0 ? "draftNumber=" + draftNumber + "," : "") +
			(copyNumber != 0 ? "copyNumber=" + copyNumber + "," : "") +
			(employeeId != 0 ? "employeeId=" + employeeId + "," : "") +
			"}";
	}

}