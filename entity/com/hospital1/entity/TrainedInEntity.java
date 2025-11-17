package com.hospital1.entity;

import java.io.Serializable;

public class TrainedInEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int physician;

	private int treatment;

	private String certificationDate;

	private String certificationExpires;

	private ProceduresEntity proceduresEntity;

	private PhysicianEntity physicianEntity;

	public int getPhysician() {
		return physician;
	}

	public void setPhysician(int physician) {
		this.physician = physician;
	}

	public int getTreatment() {
		return treatment;
	}

	public void setTreatment(int treatment) {
		this.treatment = treatment;
	}

	public String getCertificationDate() {
		return certificationDate;
	}

	public void setCertificationDate(String certificationDate) {
		this.certificationDate = certificationDate;
	}

	public String getCertificationExpires() {
		return certificationExpires;
	}

	public void setCertificationExpires(String certificationExpires) {
		this.certificationExpires = certificationExpires;
	}

	public ProceduresEntity getProceduresEntity() {
		return proceduresEntity;
	}

	public void setProceduresEntity(ProceduresEntity proceduresEntity) {
		this.proceduresEntity = proceduresEntity;
	}

	public PhysicianEntity getPhysicianEntity() {
		return physicianEntity;
	}

	public void setPhysicianEntity(PhysicianEntity physicianEntity) {
		this.physicianEntity = physicianEntity;
	}

	@Override
	public String toString() {
		return "TrainedInEntity{" +
			(physician != 0 ? "physician=" + physician + "," : "") +
			(treatment != 0 ? "treatment=" + treatment + "," : "") +
			(certificationDate != null ? " certificationDate=" + certificationDate + "," : "") +
			(certificationExpires != null ? " certificationExpires=" + certificationExpires + "," : "") +
			(proceduresEntity != null ? " proceduresEntity=" + proceduresEntity + "," : "") +
			(physicianEntity != null ? " physicianEntity=" + physicianEntity + "," : "") +
			"}";
	}

}