package com.medicineenzymeinteraction.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MedicineEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private String tradeName;

	private String fDAApproved;

	private ArrayList<MedicineEnzymeInteractionEntity> medicineEnzymeInteractionList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getTradeName() {
		return tradeName;
	}

	public void setTradeName(String tradeName) {
		this.tradeName = tradeName;
	}

	public String getFDAApproved() {
		return fDAApproved;
	}

	public void setFDAApproved(String fDAApproved) {
		this.fDAApproved = fDAApproved;
	}

	public ArrayList<MedicineEnzymeInteractionEntity> getMedicineEnzymeInteractionList() {
		return medicineEnzymeInteractionList;
	}

	public void setMedicineEnzymeInteractionList(ArrayList<MedicineEnzymeInteractionEntity> medicineEnzymeInteractionList) {
		this.medicineEnzymeInteractionList = medicineEnzymeInteractionList;
	}

	@Override
	public String toString() {
		return "MedicineEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(tradeName != null ? " tradeName=" + tradeName + "," : "") +
			(fDAApproved != null ? " fDAApproved=" + fDAApproved + "," : "") +
			(medicineEnzymeInteractionList != null ? " medicineEnzymeInteractionList=" + medicineEnzymeInteractionList + "," : "") +
			"}";
	}

}