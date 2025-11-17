package com.hospital1.entity;

import java.io.Serializable;

public class PrescribesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int physician;

	private int patient;

	private int medication;

	private String date;

	private int appointment;

	private String dose;

	private AppointmentEntity appointmentEntity;

	private MedicationEntity medicationEntity;

	private PatientEntity patientEntity;

	private PhysicianEntity physicianEntity;

	public int getPhysician() {
		return physician;
	}

	public void setPhysician(int physician) {
		this.physician = physician;
	}

	public int getPatient() {
		return patient;
	}

	public void setPatient(int patient) {
		this.patient = patient;
	}

	public int getMedication() {
		return medication;
	}

	public void setMedication(int medication) {
		this.medication = medication;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public int getAppointment() {
		return appointment;
	}

	public void setAppointment(int appointment) {
		this.appointment = appointment;
	}

	public String getDose() {
		return dose;
	}

	public void setDose(String dose) {
		this.dose = dose;
	}

	public AppointmentEntity getAppointmentEntity() {
		return appointmentEntity;
	}

	public void setAppointmentEntity(AppointmentEntity appointmentEntity) {
		this.appointmentEntity = appointmentEntity;
	}

	public MedicationEntity getMedicationEntity() {
		return medicationEntity;
	}

	public void setMedicationEntity(MedicationEntity medicationEntity) {
		this.medicationEntity = medicationEntity;
	}

	public PatientEntity getPatientEntity() {
		return patientEntity;
	}

	public void setPatientEntity(PatientEntity patientEntity) {
		this.patientEntity = patientEntity;
	}

	public PhysicianEntity getPhysicianEntity() {
		return physicianEntity;
	}

	public void setPhysicianEntity(PhysicianEntity physicianEntity) {
		this.physicianEntity = physicianEntity;
	}

	@Override
	public String toString() {
		return "PrescribesEntity{" +
			(physician != 0 ? "physician=" + physician + "," : "") +
			(patient != 0 ? "patient=" + patient + "," : "") +
			(medication != 0 ? "medication=" + medication + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(appointment != 0 ? "appointment=" + appointment + "," : "") +
			(dose != null ? " dose=" + dose + "," : "") +
			(appointmentEntity != null ? " appointmentEntity=" + appointmentEntity + "," : "") +
			(medicationEntity != null ? " medicationEntity=" + medicationEntity + "," : "") +
			(patientEntity != null ? " patientEntity=" + patientEntity + "," : "") +
			(physicianEntity != null ? " physicianEntity=" + physicianEntity + "," : "") +
			"}";
	}

}