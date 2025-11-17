package com.medicineenzymeinteraction.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class EnzymeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private String location;

	private String product;

	private String chromosome;

	private int oMIM;

	private String porphyria;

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

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getProduct() {
		return product;
	}

	public void setProduct(String product) {
		this.product = product;
	}

	public String getChromosome() {
		return chromosome;
	}

	public void setChromosome(String chromosome) {
		this.chromosome = chromosome;
	}

	public int getOMIM() {
		return oMIM;
	}

	public void setOMIM(int oMIM) {
		this.oMIM = oMIM;
	}

	public String getPorphyria() {
		return porphyria;
	}

	public void setPorphyria(String porphyria) {
		this.porphyria = porphyria;
	}

	public ArrayList<MedicineEnzymeInteractionEntity> getMedicineEnzymeInteractionList() {
		return medicineEnzymeInteractionList;
	}

	public void setMedicineEnzymeInteractionList(ArrayList<MedicineEnzymeInteractionEntity> medicineEnzymeInteractionList) {
		this.medicineEnzymeInteractionList = medicineEnzymeInteractionList;
	}

	@Override
	public String toString() {
		return "EnzymeEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(product != null ? " product=" + product + "," : "") +
			(chromosome != null ? " chromosome=" + chromosome + "," : "") +
			(oMIM != 0 ? "oMIM=" + oMIM + "," : "") +
			(porphyria != null ? " porphyria=" + porphyria + "," : "") +
			(medicineEnzymeInteractionList != null ? " medicineEnzymeInteractionList=" + medicineEnzymeInteractionList + "," : "") +
			"}";
	}

}