package com.employeehireevaluation.entity;

import java.io.Serializable;

public class EvaluationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String employeeId;

	private String yearAwarded;

	private Double bonus;

	private EmployeeEntity employeeEntity;

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getYearAwarded() {
		return yearAwarded;
	}

	public void setYearAwarded(String yearAwarded) {
		this.yearAwarded = yearAwarded;
	}

	public Double getBonus() {
		return bonus;
	}

	public void setBonus(Double bonus) {
		this.bonus = bonus;
	}

	public EmployeeEntity getEmployeeEntity() {
		return employeeEntity;
	}

	public void setEmployeeEntity(EmployeeEntity employeeEntity) {
		this.employeeEntity = employeeEntity;
	}

	@Override
	public String toString() {
		return "EvaluationEntity{" +
			(employeeId != null ? " employeeId=" + employeeId + "," : "") +
			(yearAwarded != null ? " yearAwarded=" + yearAwarded + "," : "") +
			(bonus != null ? " bonus=" + bonus + "," : "") +
			(employeeEntity != null ? " employeeEntity=" + employeeEntity + "," : "") +
			"}";
	}

}