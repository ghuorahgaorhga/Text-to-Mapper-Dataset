package com.credocworkflow.entity;

import java.io.Serializable;

public class StaffInProcessesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentId;

	private int processId;

	private int staffId;

	private String staffRoleCode;

	private String dateFrom;

	private String dateTo;

	private String otherDetails;

	private RefStaffRolesEntity refStaffRolesEntity;

	private DocumentsProcessesEntity documentsProcessesEntity;

	private StaffEntity staffEntity;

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

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public String getStaffRoleCode() {
		return staffRoleCode;
	}

	public void setStaffRoleCode(String staffRoleCode) {
		this.staffRoleCode = staffRoleCode;
	}

	public String getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(String dateFrom) {
		this.dateFrom = dateFrom;
	}

	public String getDateTo() {
		return dateTo;
	}

	public void setDateTo(String dateTo) {
		this.dateTo = dateTo;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public RefStaffRolesEntity getRefStaffRolesEntity() {
		return refStaffRolesEntity;
	}

	public void setRefStaffRolesEntity(RefStaffRolesEntity refStaffRolesEntity) {
		this.refStaffRolesEntity = refStaffRolesEntity;
	}

	public DocumentsProcessesEntity getDocumentsProcessesEntity() {
		return documentsProcessesEntity;
	}

	public void setDocumentsProcessesEntity(DocumentsProcessesEntity documentsProcessesEntity) {
		this.documentsProcessesEntity = documentsProcessesEntity;
	}

	public StaffEntity getStaffEntity() {
		return staffEntity;
	}

	public void setStaffEntity(StaffEntity staffEntity) {
		this.staffEntity = staffEntity;
	}

	@Override
	public String toString() {
		return "StaffInProcessesEntity{" +
			(documentId != 0 ? "documentId=" + documentId + "," : "") +
			(processId != 0 ? "processId=" + processId + "," : "") +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			(staffRoleCode != null ? " staffRoleCode=" + staffRoleCode + "," : "") +
			(dateFrom != null ? " dateFrom=" + dateFrom + "," : "") +
			(dateTo != null ? " dateTo=" + dateTo + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(refStaffRolesEntity != null ? " refStaffRolesEntity=" + refStaffRolesEntity + "," : "") +
			(documentsProcessesEntity != null ? " documentsProcessesEntity=" + documentsProcessesEntity + "," : "") +
			(staffEntity != null ? " staffEntity=" + staffEntity + "," : "") +
			"}";
	}

}