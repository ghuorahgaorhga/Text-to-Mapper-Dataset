package com.credoccontrolsystems.entity;

import java.io.Serializable;

public class DocumentsMailedEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentId;

	private int mailedToAddressId;

	private String mailingDate;

	private AddressesEntity addressesEntity;

	private DocumentsEntity documentsEntity;

	public int getDocumentId() {
		return documentId;
	}

	public void setDocumentId(int documentId) {
		this.documentId = documentId;
	}

	public int getMailedToAddressId() {
		return mailedToAddressId;
	}

	public void setMailedToAddressId(int mailedToAddressId) {
		this.mailedToAddressId = mailedToAddressId;
	}

	public String getMailingDate() {
		return mailingDate;
	}

	public void setMailingDate(String mailingDate) {
		this.mailingDate = mailingDate;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	public DocumentsEntity getDocumentsEntity() {
		return documentsEntity;
	}

	public void setDocumentsEntity(DocumentsEntity documentsEntity) {
		this.documentsEntity = documentsEntity;
	}

	@Override
	public String toString() {
		return "DocumentsMailedEntity{" +
			(documentId != 0 ? "documentId=" + documentId + "," : "") +
			(mailedToAddressId != 0 ? "mailedToAddressId=" + mailedToAddressId + "," : "") +
			(mailingDate != null ? " mailingDate=" + mailingDate + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(documentsEntity != null ? " documentsEntity=" + documentsEntity + "," : "") +
			"}";
	}

}