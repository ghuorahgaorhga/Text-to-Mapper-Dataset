package com.medicineenzymeinteraction.entity;

import java.io.Serializable;

public class MedicineEnzymeInteractionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int enzymeId;

	private int medicineId;

	private String interactionType;

	private MedicineEntity medicineEntity;

	private EnzymeEntity enzymeEntity;

	public int getEnzymeId() {
		return enzymeId;
	}

	public void setEnzymeId(int enzymeId) {
		this.enzymeId = enzymeId;
	}

	public int getMedicineId() {
		return medicineId;
	}

	public void setMedicineId(int medicineId) {
		this.medicineId = medicineId;
	}

	public String getInteractionType() {
		return interactionType;
	}

	public void setInteractionType(String interactionType) {
		this.interactionType = interactionType;
	}

	public MedicineEntity getMedicineEntity() {
		return medicineEntity;
	}

	public void setMedicineEntity(MedicineEntity medicineEntity) {
		this.medicineEntity = medicineEntity;
	}

	public EnzymeEntity getEnzymeEntity() {
		return enzymeEntity;
	}

	public void setEnzymeEntity(EnzymeEntity enzymeEntity) {
		this.enzymeEntity = enzymeEntity;
	}

	@Override
	public String toString() {
		return "MedicineEnzymeInteractionEntity{" +
			(enzymeId != 0 ? "enzymeId=" + enzymeId + "," : "") +
			(medicineId != 0 ? "medicineId=" + medicineId + "," : "") +
			(interactionType != null ? " interactionType=" + interactionType + "," : "") +
			(medicineEntity != null ? " medicineEntity=" + medicineEntity + "," : "") +
			(enzymeEntity != null ? " enzymeEntity=" + enzymeEntity + "," : "") +
			"}";
	}

}