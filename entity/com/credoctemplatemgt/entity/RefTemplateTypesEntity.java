package com.credoctemplatemgt.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefTemplateTypesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String templateTypeCode;

	private String templateTypeDescription;

	private ArrayList<TemplatesEntity> templatesList;

	public String getTemplateTypeCode() {
		return templateTypeCode;
	}

	public void setTemplateTypeCode(String templateTypeCode) {
		this.templateTypeCode = templateTypeCode;
	}

	public String getTemplateTypeDescription() {
		return templateTypeDescription;
	}

	public void setTemplateTypeDescription(String templateTypeDescription) {
		this.templateTypeDescription = templateTypeDescription;
	}

	public ArrayList<TemplatesEntity> getTemplatesList() {
		return templatesList;
	}

	public void setTemplatesList(ArrayList<TemplatesEntity> templatesList) {
		this.templatesList = templatesList;
	}

	@Override
	public String toString() {
		return "RefTemplateTypesEntity{" +
			(templateTypeCode != null ? " templateTypeCode=" + templateTypeCode + "," : "") +
			(templateTypeDescription != null ? " templateTypeDescription=" + templateTypeDescription + "," : "") +
			(templatesList != null ? " templatesList=" + templatesList + "," : "") +
			"}";
	}

}