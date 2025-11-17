package com.departmentmanagement.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DepartmentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int departmentId;

	private String name;

	private String creation;

	private int ranking;

	private Double budgetInBillions;

	private Double numEmployees;

	private ArrayList<ManagementEntity> managementList;

	public int getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(int departmentId) {
		this.departmentId = departmentId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCreation() {
		return creation;
	}

	public void setCreation(String creation) {
		this.creation = creation;
	}

	public int getRanking() {
		return ranking;
	}

	public void setRanking(int ranking) {
		this.ranking = ranking;
	}

	public Double getBudgetInBillions() {
		return budgetInBillions;
	}

	public void setBudgetInBillions(Double budgetInBillions) {
		this.budgetInBillions = budgetInBillions;
	}

	public Double getNumEmployees() {
		return numEmployees;
	}

	public void setNumEmployees(Double numEmployees) {
		this.numEmployees = numEmployees;
	}

	public ArrayList<ManagementEntity> getManagementList() {
		return managementList;
	}

	public void setManagementList(ArrayList<ManagementEntity> managementList) {
		this.managementList = managementList;
	}

	@Override
	public String toString() {
		return "DepartmentEntity{" +
			(departmentId != 0 ? "departmentId=" + departmentId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(creation != null ? " creation=" + creation + "," : "") +
			(ranking != 0 ? "ranking=" + ranking + "," : "") +
			(budgetInBillions != null ? " budgetInBillions=" + budgetInBillions + "," : "") +
			(numEmployees != null ? " numEmployees=" + numEmployees + "," : "") +
			(managementList != null ? " managementList=" + managementList + "," : "") +
			"}";
	}

}