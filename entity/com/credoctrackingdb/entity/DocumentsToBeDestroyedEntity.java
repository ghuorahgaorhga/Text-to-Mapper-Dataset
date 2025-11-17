package com.credoctrackingdb.entity;

import java.io.Serializable;

public class DocumentsToBeDestroyedEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentId;

	private int destructionAuthorisedByEmployeeId;

	private int destroyedByEmployeeId;

	private String plannedDestructionDate;

	private String actualDestructionDate;

	private String otherDetails;

	private AllDocumentsEntity allDocumentsEntity;

	private RefCalendarEntity refCalendarEntity;

	private EmployeesEntity employeesEntity;

	public int getDocumentId() {
		return documentId;
	}

	public void setDocumentId(int documentId) {
		this.documentId = documentId;
	}

	public int getDestructionAuthorisedByEmployeeId() {
		return destructionAuthorisedByEmployeeId;
	}

	public void setDestructionAuthorisedByEmployeeId(int destructionAuthorisedByEmployeeId) {
		this.destructionAuthorisedByEmployeeId = destructionAuthorisedByEmployeeId;
	}

	public int getDestroyedByEmployeeId() {
		return destroyedByEmployeeId;
	}

	public void setDestroyedByEmployeeId(int destroyedByEmployeeId) {
		this.destroyedByEmployeeId = destroyedByEmployeeId;
	}

	public String getPlannedDestructionDate() {
		return plannedDestructionDate;
	}

	public void setPlannedDestructionDate(String plannedDestructionDate) {
		this.plannedDestructionDate = plannedDestructionDate;
	}

	public String getActualDestructionDate() {
		return actualDestructionDate;
	}

	public void setActualDestructionDate(String actualDestructionDate) {
		this.actualDestructionDate = actualDestructionDate;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public AllDocumentsEntity getAllDocumentsEntity() {
		return allDocumentsEntity;
	}

	public void setAllDocumentsEntity(AllDocumentsEntity allDocumentsEntity) {
		this.allDocumentsEntity = allDocumentsEntity;
	}

	public RefCalendarEntity getRefCalendarEntity() {
		return refCalendarEntity;
	}

	public void setRefCalendarEntity(RefCalendarEntity refCalendarEntity) {
		this.refCalendarEntity = refCalendarEntity;
	}

	public EmployeesEntity getEmployeesEntity() {
		return employeesEntity;
	}

	public void setEmployeesEntity(EmployeesEntity employeesEntity) {
		this.employeesEntity = employeesEntity;
	}

	@Override
	public String toString() {
		return "DocumentsToBeDestroyedEntity{" +
			(documentId != 0 ? "documentId=" + documentId + "," : "") +
			(destructionAuthorisedByEmployeeId != 0 ? "destructionAuthorisedByEmployeeId=" + destructionAuthorisedByEmployeeId + "," : "") +
			(destroyedByEmployeeId != 0 ? "destroyedByEmployeeId=" + destroyedByEmployeeId + "," : "") +
			(plannedDestructionDate != null ? " plannedDestructionDate=" + plannedDestructionDate + "," : "") +
			(actualDestructionDate != null ? " actualDestructionDate=" + actualDestructionDate + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(allDocumentsEntity != null ? " allDocumentsEntity=" + allDocumentsEntity + "," : "") +
			(refCalendarEntity != null ? " refCalendarEntity=" + refCalendarEntity + "," : "") +
			(employeesEntity != null ? " employeesEntity=" + employeesEntity + "," : "") +
			"}";
	}

}