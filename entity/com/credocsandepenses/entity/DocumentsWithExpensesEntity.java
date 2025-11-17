package com.credocsandepenses.entity;

import java.io.Serializable;

public class DocumentsWithExpensesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentId;

	private String budgetTypeCode;

	private String documentDetails;

	private DocumentsEntity documentsEntity;

	private RefBudgetCodesEntity refBudgetCodesEntity;

	public int getDocumentId() {
		return documentId;
	}

	public void setDocumentId(int documentId) {
		this.documentId = documentId;
	}

	public String getBudgetTypeCode() {
		return budgetTypeCode;
	}

	public void setBudgetTypeCode(String budgetTypeCode) {
		this.budgetTypeCode = budgetTypeCode;
	}

	public String getDocumentDetails() {
		return documentDetails;
	}

	public void setDocumentDetails(String documentDetails) {
		this.documentDetails = documentDetails;
	}

	public DocumentsEntity getDocumentsEntity() {
		return documentsEntity;
	}

	public void setDocumentsEntity(DocumentsEntity documentsEntity) {
		this.documentsEntity = documentsEntity;
	}

	public RefBudgetCodesEntity getRefBudgetCodesEntity() {
		return refBudgetCodesEntity;
	}

	public void setRefBudgetCodesEntity(RefBudgetCodesEntity refBudgetCodesEntity) {
		this.refBudgetCodesEntity = refBudgetCodesEntity;
	}

	@Override
	public String toString() {
		return "DocumentsWithExpensesEntity{" +
			(documentId != 0 ? "documentId=" + documentId + "," : "") +
			(budgetTypeCode != null ? " budgetTypeCode=" + budgetTypeCode + "," : "") +
			(documentDetails != null ? " documentDetails=" + documentDetails + "," : "") +
			(documentsEntity != null ? " documentsEntity=" + documentsEntity + "," : "") +
			(refBudgetCodesEntity != null ? " refBudgetCodesEntity=" + refBudgetCodesEntity + "," : "") +
			"}";
	}

}