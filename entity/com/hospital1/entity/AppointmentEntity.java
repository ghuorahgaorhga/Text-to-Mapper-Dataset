package com.hospital1.entity;

import java.io.Serializable;

public class AppointmentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int appointmentID;

	private int patient;

	private int prepNurse;

	private int physician;

	private String start;

	private String end;

	private String examinationRoom;

	private PhysicianEntity physicianEntity;

	private NurseEntity nurseEntity;

	private PatientEntity patientEntity;

	private PrescribesEntity prescribesEntity;

	public int getAppointmentID() {
		return appointmentID;
	}

	public void setAppointmentID(int appointmentID) {
		this.appointmentID = appointmentID;
	}

	public int getPatient() {
		return patient;
	}

	public void setPatient(int patient) {
		this.patient = patient;
	}

	public int getPrepNurse() {
		return prepNurse;
	}

	public void setPrepNurse(int prepNurse) {
		this.prepNurse = prepNurse;
	}

	public int getPhysician() {
		return physician;
	}

	public void setPhysician(int physician) {
		this.physician = physician;
	}

	public String getStart() {
		return start;
	}

	public void setStart(String start) {
		this.start = start;
	}

	public String getEnd() {
		return end;
	}

	public void setEnd(String end) {
		this.end = end;
	}

	public String getExaminationRoom() {
		return examinationRoom;
	}

	public void setExaminationRoom(String examinationRoom) {
		this.examinationRoom = examinationRoom;
	}

	public PhysicianEntity getPhysicianEntity() {
		return physicianEntity;
	}

	public void setPhysicianEntity(PhysicianEntity physicianEntity) {
		this.physicianEntity = physicianEntity;
	}

	public NurseEntity getNurseEntity() {
		return nurseEntity;
	}

	public void setNurseEntity(NurseEntity nurseEntity) {
		this.nurseEntity = nurseEntity;
	}

	public PatientEntity getPatientEntity() {
		return patientEntity;
	}

	public void setPatientEntity(PatientEntity patientEntity) {
		this.patientEntity = patientEntity;
	}

	public PrescribesEntity getPrescribesEntity() {
		return prescribesEntity;
	}

	public void setPrescribesEntity(PrescribesEntity prescribesEntity) {
		this.prescribesEntity = prescribesEntity;
	}

	@Override
	public String toString() {
		return "AppointmentEntity{" +
			(appointmentID != 0 ? "appointmentID=" + appointmentID + "," : "") +
			(patient != 0 ? "patient=" + patient + "," : "") +
			(prepNurse != 0 ? "prepNurse=" + prepNurse + "," : "") +
			(physician != 0 ? "physician=" + physician + "," : "") +
			(start != null ? " start=" + start + "," : "") +
			(end != null ? " end=" + end + "," : "") +
			(examinationRoom != null ? " examinationRoom=" + examinationRoom + "," : "") +
			(physicianEntity != null ? " physicianEntity=" + physicianEntity + "," : "") +
			(nurseEntity != null ? " nurseEntity=" + nurseEntity + "," : "") +
			(patientEntity != null ? " patientEntity=" + patientEntity + "," : "") +
			(prescribesEntity != null ? " prescribesEntity=" + prescribesEntity + "," : "") +
			"}";
	}

}