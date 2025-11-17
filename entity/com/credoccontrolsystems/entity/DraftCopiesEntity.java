package com.credoccontrolsystems.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DraftCopiesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentId;

	private int draftNumber;

	private int copyNumber;

	private DocumentDraftsEntity documentDraftsEntity;

	private ArrayList<EmployeesEntity> employeesList;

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

	public DocumentDraftsEntity getDocumentDraftsEntity() {
		return documentDraftsEntity;
	}

	public void setDocumentDraftsEntity(DocumentDraftsEntity documentDraftsEntity) {
		this.documentDraftsEntity = documentDraftsEntity;
	}

	public ArrayList<EmployeesEntity> getEmployeesList() {
		return employeesList;
	}

	public void setEmployeesList(ArrayList<EmployeesEntity> employeesList) {
		this.employeesList = employeesList;
	}

	@Override
	public String toString() {
		return "DraftCopiesEntity{" +
			(documentId != 0 ? "documentId=" + documentId + "," : "") +
			(draftNumber != 0 ? "draftNumber=" + draftNumber + "," : "") +
			(copyNumber != 0 ? "copyNumber=" + copyNumber + "," : "") +
			(documentDraftsEntity != null ? " documentDraftsEntity=" + documentDraftsEntity + "," : "") +
			(employeesList != null ? " employeesList=" + employeesList + "," : "") +
			"}";
	}

}