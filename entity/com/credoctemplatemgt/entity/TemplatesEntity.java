package com.credoctemplatemgt.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TemplatesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int templateId;

	private int versionNumber;

	private String templateTypeCode;

	private String dateEffectiveFrom;

	private String dateEffectiveTo;

	private String templateDetails;

	private RefTemplateTypesEntity refTemplateTypesEntity;

	private ArrayList<DocumentsEntity> documentsList;

	public int getTemplateId() {
		return templateId;
	}

	public void setTemplateId(int templateId) {
		this.templateId = templateId;
	}

	public int getVersionNumber() {
		return versionNumber;
	}

	public void setVersionNumber(int versionNumber) {
		this.versionNumber = versionNumber;
	}

	public String getTemplateTypeCode() {
		return templateTypeCode;
	}

	public void setTemplateTypeCode(String templateTypeCode) {
		this.templateTypeCode = templateTypeCode;
	}

	public String getDateEffectiveFrom() {
		return dateEffectiveFrom;
	}

	public void setDateEffectiveFrom(String dateEffectiveFrom) {
		this.dateEffectiveFrom = dateEffectiveFrom;
	}

	public String getDateEffectiveTo() {
		return dateEffectiveTo;
	}

	public void setDateEffectiveTo(String dateEffectiveTo) {
		this.dateEffectiveTo = dateEffectiveTo;
	}

	public String getTemplateDetails() {
		return templateDetails;
	}

	public void setTemplateDetails(String templateDetails) {
		this.templateDetails = templateDetails;
	}

	public RefTemplateTypesEntity getRefTemplateTypesEntity() {
		return refTemplateTypesEntity;
	}

	public void setRefTemplateTypesEntity(RefTemplateTypesEntity refTemplateTypesEntity) {
		this.refTemplateTypesEntity = refTemplateTypesEntity;
	}

	public ArrayList<DocumentsEntity> getDocumentsList() {
		return documentsList;
	}

	public void setDocumentsList(ArrayList<DocumentsEntity> documentsList) {
		this.documentsList = documentsList;
	}

	@Override
	public String toString() {
		return "TemplatesEntity{" +
			(templateId != 0 ? "templateId=" + templateId + "," : "") +
			(versionNumber != 0 ? "versionNumber=" + versionNumber + "," : "") +
			(templateTypeCode != null ? " templateTypeCode=" + templateTypeCode + "," : "") +
			(dateEffectiveFrom != null ? " dateEffectiveFrom=" + dateEffectiveFrom + "," : "") +
			(dateEffectiveTo != null ? " dateEffectiveTo=" + dateEffectiveTo + "," : "") +
			(templateDetails != null ? " templateDetails=" + templateDetails + "," : "") +
			(refTemplateTypesEntity != null ? " refTemplateTypesEntity=" + refTemplateTypesEntity + "," : "") +
			(documentsList != null ? " documentsList=" + documentsList + "," : "") +
			"}";
	}

}