package com.hospital1.entity;

import java.io.Serializable;

public class UndergoesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int patient;

	private int procedures;

	private int stay;

	private String dateUndergoes;

	private int physician;

	private int assistingNurse;

	private NurseEntity nurseEntity;

	private PhysicianEntity physicianEntity;

	private StayEntity stayEntity;

	private ProceduresEntity proceduresEntity;

	private PatientEntity patientEntity;

	public int getPatient() {
		return patient;
	}

	public void setPatient(int patient) {
		this.patient = patient;
	}

	public int getProcedures() {
		return procedures;
	}

	public void setProcedures(int procedures) {
		this.procedures = procedures;
	}

	public int getStay() {
		return stay;
	}

	public void setStay(int stay) {
		this.stay = stay;
	}

	public String getDateUndergoes() {
		return dateUndergoes;
	}

	public void setDateUndergoes(String dateUndergoes) {
		this.dateUndergoes = dateUndergoes;
	}

	public int getPhysician() {
		return physician;
	}

	public void setPhysician(int physician) {
		this.physician = physician;
	}

	public int getAssistingNurse() {
		return assistingNurse;
	}

	public void setAssistingNurse(int assistingNurse) {
		this.assistingNurse = assistingNurse;
	}

	public NurseEntity getNurseEntity() {
		return nurseEntity;
	}

	public void setNurseEntity(NurseEntity nurseEntity) {
		this.nurseEntity = nurseEntity;
	}

	public PhysicianEntity getPhysicianEntity() {
		return physicianEntity;
	}

	public void setPhysicianEntity(PhysicianEntity physicianEntity) {
		this.physicianEntity = physicianEntity;
	}

	public StayEntity getStayEntity() {
		return stayEntity;
	}

	public void setStayEntity(StayEntity stayEntity) {
		this.stayEntity = stayEntity;
	}

	public ProceduresEntity getProceduresEntity() {
		return proceduresEntity;
	}

	public void setProceduresEntity(ProceduresEntity proceduresEntity) {
		this.proceduresEntity = proceduresEntity;
	}

	public PatientEntity getPatientEntity() {
		return patientEntity;
	}

	public void setPatientEntity(PatientEntity patientEntity) {
		this.patientEntity = patientEntity;
	}

	@Override
	public String toString() {
		return "UndergoesEntity{" +
			(patient != 0 ? "patient=" + patient + "," : "") +
			(procedures != 0 ? "procedures=" + procedures + "," : "") +
			(stay != 0 ? "stay=" + stay + "," : "") +
			(dateUndergoes != null ? " dateUndergoes=" + dateUndergoes + "," : "") +
			(physician != 0 ? "physician=" + physician + "," : "") +
			(assistingNurse != 0 ? "assistingNurse=" + assistingNurse + "," : "") +
			(nurseEntity != null ? " nurseEntity=" + nurseEntity + "," : "") +
			(physicianEntity != null ? " physicianEntity=" + physicianEntity + "," : "") +
			(stayEntity != null ? " stayEntity=" + stayEntity + "," : "") +
			(proceduresEntity != null ? " proceduresEntity=" + proceduresEntity + "," : "") +
			(patientEntity != null ? " patientEntity=" + patientEntity + "," : "") +
			"}";
	}

}