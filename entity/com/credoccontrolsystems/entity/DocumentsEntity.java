package com.credoccontrolsystems.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DocumentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentId;

	private String documentStatusCode;

	private String documentTypeCode;

	private String shippingAgentCode;

	private String receiptDate;

	private String receiptNumber;

	private String otherDetails;

	private RefShippingAgentsEntity refShippingAgentsEntity;

	private RefDocumentStatusEntity refDocumentStatusEntity;

	private RefDocumentTypesEntity refDocumentTypesEntity;

	private ArrayList<DocumentDraftsEntity> documentDraftsList;

	private ArrayList<DocumentsMailedEntity> documentsMailedList;

	public int getDocumentId() {
		return documentId;
	}

	public void setDocumentId(int documentId) {
		this.documentId = documentId;
	}

	public String getDocumentStatusCode() {
		return documentStatusCode;
	}

	public void setDocumentStatusCode(String documentStatusCode) {
		this.documentStatusCode = documentStatusCode;
	}

	public String getDocumentTypeCode() {
		return documentTypeCode;
	}

	public void setDocumentTypeCode(String documentTypeCode) {
		this.documentTypeCode = documentTypeCode;
	}

	public String getShippingAgentCode() {
		return shippingAgentCode;
	}

	public void setShippingAgentCode(String shippingAgentCode) {
		this.shippingAgentCode = shippingAgentCode;
	}

	public String getReceiptDate() {
		return receiptDate;
	}

	public void setReceiptDate(String receiptDate) {
		this.receiptDate = receiptDate;
	}

	public String getReceiptNumber() {
		return receiptNumber;
	}

	public void setReceiptNumber(String receiptNumber) {
		this.receiptNumber = receiptNumber;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public RefShippingAgentsEntity getRefShippingAgentsEntity() {
		return refShippingAgentsEntity;
	}

	public void setRefShippingAgentsEntity(RefShippingAgentsEntity refShippingAgentsEntity) {
		this.refShippingAgentsEntity = refShippingAgentsEntity;
	}

	public RefDocumentStatusEntity getRefDocumentStatusEntity() {
		return refDocumentStatusEntity;
	}

	public void setRefDocumentStatusEntity(RefDocumentStatusEntity refDocumentStatusEntity) {
		this.refDocumentStatusEntity = refDocumentStatusEntity;
	}

	public RefDocumentTypesEntity getRefDocumentTypesEntity() {
		return refDocumentTypesEntity;
	}

	public void setRefDocumentTypesEntity(RefDocumentTypesEntity refDocumentTypesEntity) {
		this.refDocumentTypesEntity = refDocumentTypesEntity;
	}

	public ArrayList<DocumentDraftsEntity> getDocumentDraftsList() {
		return documentDraftsList;
	}

	public void setDocumentDraftsList(ArrayList<DocumentDraftsEntity> documentDraftsList) {
		this.documentDraftsList = documentDraftsList;
	}

	public ArrayList<DocumentsMailedEntity> getDocumentsMailedList() {
		return documentsMailedList;
	}

	public void setDocumentsMailedList(ArrayList<DocumentsMailedEntity> documentsMailedList) {
		this.documentsMailedList = documentsMailedList;
	}

	@Override
	public String toString() {
		return "DocumentsEntity{" +
			(documentId != 0 ? "documentId=" + documentId + "," : "") +
			(documentStatusCode != null ? " documentStatusCode=" + documentStatusCode + "," : "") +
			(documentTypeCode != null ? " documentTypeCode=" + documentTypeCode + "," : "") +
			(shippingAgentCode != null ? " shippingAgentCode=" + shippingAgentCode + "," : "") +
			(receiptDate != null ? " receiptDate=" + receiptDate + "," : "") +
			(receiptNumber != null ? " receiptNumber=" + receiptNumber + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(refShippingAgentsEntity != null ? " refShippingAgentsEntity=" + refShippingAgentsEntity + "," : "") +
			(refDocumentStatusEntity != null ? " refDocumentStatusEntity=" + refDocumentStatusEntity + "," : "") +
			(refDocumentTypesEntity != null ? " refDocumentTypesEntity=" + refDocumentTypesEntity + "," : "") +
			(documentDraftsList != null ? " documentDraftsList=" + documentDraftsList + "," : "") +
			(documentsMailedList != null ? " documentsMailedList=" + documentsMailedList + "," : "") +
			"}";
	}

}