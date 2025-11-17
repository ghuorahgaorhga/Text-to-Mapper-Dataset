package com.loan1.entity;

import java.io.Serializable;

public class LoanEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String loanId;

	private String loanType;

	private String custId;

	private String branchId;

	private int amount;

	private CustomerEntity customerEntity;

	private BankEntity bankEntity;

	public String getLoanId() {
		return loanId;
	}

	public void setLoanId(String loanId) {
		this.loanId = loanId;
	}

	public String getLoanType() {
		return loanType;
	}

	public void setLoanType(String loanType) {
		this.loanType = loanType;
	}

	public String getCustId() {
		return custId;
	}

	public void setCustId(String custId) {
		this.custId = custId;
	}

	public String getBranchId() {
		return branchId;
	}

	public void setBranchId(String branchId) {
		this.branchId = branchId;
	}

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	public CustomerEntity getCustomerEntity() {
		return customerEntity;
	}

	public void setCustomerEntity(CustomerEntity customerEntity) {
		this.customerEntity = customerEntity;
	}

	public BankEntity getBankEntity() {
		return bankEntity;
	}

	public void setBankEntity(BankEntity bankEntity) {
		this.bankEntity = bankEntity;
	}

	@Override
	public String toString() {
		return "LoanEntity{" +
			(loanId != null ? " loanId=" + loanId + "," : "") +
			(loanType != null ? " loanType=" + loanType + "," : "") +
			(custId != null ? " custId=" + custId + "," : "") +
			(branchId != null ? " branchId=" + branchId + "," : "") +
			(amount != 0 ? "amount=" + amount + "," : "") +
			(customerEntity != null ? " customerEntity=" + customerEntity + "," : "") +
			(bankEntity != null ? " bankEntity=" + bankEntity + "," : "") +
			"}";
	}

}