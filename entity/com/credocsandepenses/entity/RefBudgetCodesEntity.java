package com.credocsandepenses.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefBudgetCodesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String budgetTypeCode;

	private String budgetTypeDescription;

	private ArrayList<DocumentsWithExpensesEntity> documentsWithExpensesList;

	public String getBudgetTypeCode() {
		return budgetTypeCode;
	}

	public void setBudgetTypeCode(String budgetTypeCode) {
		this.budgetTypeCode = budgetTypeCode;
	}

	public String getBudgetTypeDescription() {
		return budgetTypeDescription;
	}

	public void setBudgetTypeDescription(String budgetTypeDescription) {
		this.budgetTypeDescription = budgetTypeDescription;
	}

	public ArrayList<DocumentsWithExpensesEntity> getDocumentsWithExpensesList() {
		return documentsWithExpensesList;
	}

	public void setDocumentsWithExpensesList(ArrayList<DocumentsWithExpensesEntity> documentsWithExpensesList) {
		this.documentsWithExpensesList = documentsWithExpensesList;
	}

	@Override
	public String toString() {
		return "RefBudgetCodesEntity{" +
			(budgetTypeCode != null ? " budgetTypeCode=" + budgetTypeCode + "," : "") +
			(budgetTypeDescription != null ? " budgetTypeDescription=" + budgetTypeDescription + "," : "") +
			(documentsWithExpensesList != null ? " documentsWithExpensesList=" + documentsWithExpensesList + "," : "") +
			"}";
	}

}