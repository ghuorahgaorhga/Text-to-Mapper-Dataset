package com.credoctemplatemgt.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DocumentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentId;

	private int templateId;

	private String documentName;

	private String documentDescription;

	private String otherDetails;

	private TemplatesEntity templatesEntity;

	private ArrayList<ParagraphsEntity> paragraphsList;

	public int getDocumentId() {
		return documentId;
	}

	public void setDocumentId(int documentId) {
		this.documentId = documentId;
	}

	public int getTemplateId() {
		return templateId;
	}

	public void setTemplateId(int templateId) {
		this.templateId = templateId;
	}

	public String getDocumentName() {
		return documentName;
	}

	public void setDocumentName(String documentName) {
		this.documentName = documentName;
	}

	public String getDocumentDescription() {
		return documentDescription;
	}

	public void setDocumentDescription(String documentDescription) {
		this.documentDescription = documentDescription;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public TemplatesEntity getTemplatesEntity() {
		return templatesEntity;
	}

	public void setTemplatesEntity(TemplatesEntity templatesEntity) {
		this.templatesEntity = templatesEntity;
	}

	public ArrayList<ParagraphsEntity> getParagraphsList() {
		return paragraphsList;
	}

	public void setParagraphsList(ArrayList<ParagraphsEntity> paragraphsList) {
		this.paragraphsList = paragraphsList;
	}

	@Override
	public String toString() {
		return "DocumentsEntity{" +
			(documentId != 0 ? "documentId=" + documentId + "," : "") +
			(templateId != 0 ? "templateId=" + templateId + "," : "") +
			(documentName != null ? " documentName=" + documentName + "," : "") +
			(documentDescription != null ? " documentDescription=" + documentDescription + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(templatesEntity != null ? " templatesEntity=" + templatesEntity + "," : "") +
			(paragraphsList != null ? " paragraphsList=" + paragraphsList + "," : "") +
			"}";
	}

}