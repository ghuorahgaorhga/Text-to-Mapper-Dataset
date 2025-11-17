package com.egovernment.entity;

import java.io.Serializable;

public class PartyFormsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int partyId;

	private int formId;

	private String dateCompletionStarted;

	private String formStatusCode;

	private String dateFullyCompleted;

	private FormsEntity formsEntity;

	private PartiesEntity partiesEntity;

	public int getPartyId() {
		return partyId;
	}

	public void setPartyId(int partyId) {
		this.partyId = partyId;
	}

	public int getFormId() {
		return formId;
	}

	public void setFormId(int formId) {
		this.formId = formId;
	}

	public String getDateCompletionStarted() {
		return dateCompletionStarted;
	}

	public void setDateCompletionStarted(String dateCompletionStarted) {
		this.dateCompletionStarted = dateCompletionStarted;
	}

	public String getFormStatusCode() {
		return formStatusCode;
	}

	public void setFormStatusCode(String formStatusCode) {
		this.formStatusCode = formStatusCode;
	}

	public String getDateFullyCompleted() {
		return dateFullyCompleted;
	}

	public void setDateFullyCompleted(String dateFullyCompleted) {
		this.dateFullyCompleted = dateFullyCompleted;
	}

	public FormsEntity getFormsEntity() {
		return formsEntity;
	}

	public void setFormsEntity(FormsEntity formsEntity) {
		this.formsEntity = formsEntity;
	}

	public PartiesEntity getPartiesEntity() {
		return partiesEntity;
	}

	public void setPartiesEntity(PartiesEntity partiesEntity) {
		this.partiesEntity = partiesEntity;
	}

	@Override
	public String toString() {
		return "PartyFormsEntity{" +
			(partyId != 0 ? "partyId=" + partyId + "," : "") +
			(formId != 0 ? "formId=" + formId + "," : "") +
			(dateCompletionStarted != null ? " dateCompletionStarted=" + dateCompletionStarted + "," : "") +
			(formStatusCode != null ? " formStatusCode=" + formStatusCode + "," : "") +
			(dateFullyCompleted != null ? " dateFullyCompleted=" + dateFullyCompleted + "," : "") +
			(formsEntity != null ? " formsEntity=" + formsEntity + "," : "") +
			(partiesEntity != null ? " partiesEntity=" + partiesEntity + "," : "") +
			"}";
	}

}