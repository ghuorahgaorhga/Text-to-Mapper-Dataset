package com.schoolfinance.entity;

import java.io.Serializable;

public class BudgetEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int schoolId;

	private int year;

	private int budgeted;

	private Double totalBudgetPercentBudgeted;

	private int invested;

	private Double totalBudgetPercentInvested;

	private String budgetInvestedPercent;

	private SchoolEntity schoolEntity;

	public int getSchoolId() {
		return schoolId;
	}

	public void setSchoolId(int schoolId) {
		this.schoolId = schoolId;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public int getBudgeted() {
		return budgeted;
	}

	public void setBudgeted(int budgeted) {
		this.budgeted = budgeted;
	}

	public Double getTotalBudgetPercentBudgeted() {
		return totalBudgetPercentBudgeted;
	}

	public void setTotalBudgetPercentBudgeted(Double totalBudgetPercentBudgeted) {
		this.totalBudgetPercentBudgeted = totalBudgetPercentBudgeted;
	}

	public int getInvested() {
		return invested;
	}

	public void setInvested(int invested) {
		this.invested = invested;
	}

	public Double getTotalBudgetPercentInvested() {
		return totalBudgetPercentInvested;
	}

	public void setTotalBudgetPercentInvested(Double totalBudgetPercentInvested) {
		this.totalBudgetPercentInvested = totalBudgetPercentInvested;
	}

	public String getBudgetInvestedPercent() {
		return budgetInvestedPercent;
	}

	public void setBudgetInvestedPercent(String budgetInvestedPercent) {
		this.budgetInvestedPercent = budgetInvestedPercent;
	}

	public SchoolEntity getSchoolEntity() {
		return schoolEntity;
	}

	public void setSchoolEntity(SchoolEntity schoolEntity) {
		this.schoolEntity = schoolEntity;
	}

	@Override
	public String toString() {
		return "BudgetEntity{" +
			(schoolId != 0 ? "schoolId=" + schoolId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(budgeted != 0 ? "budgeted=" + budgeted + "," : "") +
			(totalBudgetPercentBudgeted != null ? " totalBudgetPercentBudgeted=" + totalBudgetPercentBudgeted + "," : "") +
			(invested != 0 ? "invested=" + invested + "," : "") +
			(totalBudgetPercentInvested != null ? " totalBudgetPercentInvested=" + totalBudgetPercentInvested + "," : "") +
			(budgetInvestedPercent != null ? " budgetInvestedPercent=" + budgetInvestedPercent + "," : "") +
			(schoolEntity != null ? " schoolEntity=" + schoolEntity + "," : "") +
			"}";
	}

}