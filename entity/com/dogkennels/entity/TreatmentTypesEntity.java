package com.dogkennels.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TreatmentTypesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String treatmentTypeCode;

	private String treatmentTypeDescription;

	private ArrayList<TreatmentsEntity> treatmentsList;

	public String getTreatmentTypeCode() {
		return treatmentTypeCode;
	}

	public void setTreatmentTypeCode(String treatmentTypeCode) {
		this.treatmentTypeCode = treatmentTypeCode;
	}

	public String getTreatmentTypeDescription() {
		return treatmentTypeDescription;
	}

	public void setTreatmentTypeDescription(String treatmentTypeDescription) {
		this.treatmentTypeDescription = treatmentTypeDescription;
	}

	public ArrayList<TreatmentsEntity> getTreatmentsList() {
		return treatmentsList;
	}

	public void setTreatmentsList(ArrayList<TreatmentsEntity> treatmentsList) {
		this.treatmentsList = treatmentsList;
	}

	@Override
	public String toString() {
		return "TreatmentTypesEntity{" +
			(treatmentTypeCode != null ? " treatmentTypeCode=" + treatmentTypeCode + "," : "") +
			(treatmentTypeDescription != null ? " treatmentTypeDescription=" + treatmentTypeDescription + "," : "") +
			(treatmentsList != null ? " treatmentsList=" + treatmentsList + "," : "") +
			"}";
	}

}