package com.dogkennels.entity;

import java.io.Serializable;

public class TreatmentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int treatmentId;

	private int dogId;

	private int professionalId;

	private String treatmentTypeCode;

	private String dateOfTreatment;

	private Double costOfTreatment;

	private DogsEntity dogsEntity;

	private ProfessionalsEntity professionalsEntity;

	private TreatmentTypesEntity treatmentTypesEntity;

	public int getTreatmentId() {
		return treatmentId;
	}

	public void setTreatmentId(int treatmentId) {
		this.treatmentId = treatmentId;
	}

	public int getDogId() {
		return dogId;
	}

	public void setDogId(int dogId) {
		this.dogId = dogId;
	}

	public int getProfessionalId() {
		return professionalId;
	}

	public void setProfessionalId(int professionalId) {
		this.professionalId = professionalId;
	}

	public String getTreatmentTypeCode() {
		return treatmentTypeCode;
	}

	public void setTreatmentTypeCode(String treatmentTypeCode) {
		this.treatmentTypeCode = treatmentTypeCode;
	}

	public String getDateOfTreatment() {
		return dateOfTreatment;
	}

	public void setDateOfTreatment(String dateOfTreatment) {
		this.dateOfTreatment = dateOfTreatment;
	}

	public Double getCostOfTreatment() {
		return costOfTreatment;
	}

	public void setCostOfTreatment(Double costOfTreatment) {
		this.costOfTreatment = costOfTreatment;
	}

	public DogsEntity getDogsEntity() {
		return dogsEntity;
	}

	public void setDogsEntity(DogsEntity dogsEntity) {
		this.dogsEntity = dogsEntity;
	}

	public ProfessionalsEntity getProfessionalsEntity() {
		return professionalsEntity;
	}

	public void setProfessionalsEntity(ProfessionalsEntity professionalsEntity) {
		this.professionalsEntity = professionalsEntity;
	}

	public TreatmentTypesEntity getTreatmentTypesEntity() {
		return treatmentTypesEntity;
	}

	public void setTreatmentTypesEntity(TreatmentTypesEntity treatmentTypesEntity) {
		this.treatmentTypesEntity = treatmentTypesEntity;
	}

	@Override
	public String toString() {
		return "TreatmentsEntity{" +
			(treatmentId != 0 ? "treatmentId=" + treatmentId + "," : "") +
			(dogId != 0 ? "dogId=" + dogId + "," : "") +
			(professionalId != 0 ? "professionalId=" + professionalId + "," : "") +
			(treatmentTypeCode != null ? " treatmentTypeCode=" + treatmentTypeCode + "," : "") +
			(dateOfTreatment != null ? " dateOfTreatment=" + dateOfTreatment + "," : "") +
			(costOfTreatment != null ? " costOfTreatment=" + costOfTreatment + "," : "") +
			(dogsEntity != null ? " dogsEntity=" + dogsEntity + "," : "") +
			(professionalsEntity != null ? " professionalsEntity=" + professionalsEntity + "," : "") +
			(treatmentTypesEntity != null ? " treatmentTypesEntity=" + treatmentTypesEntity + "," : "") +
			"}";
	}

}