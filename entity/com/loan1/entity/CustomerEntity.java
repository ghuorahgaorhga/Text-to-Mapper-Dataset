package com.loan1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String custId;

	private String custName;

	private String accType;

	private int accBal;

	private int noOfLoans;

	private int creditScore;

	private int branchId;

	private String state;

	private BankEntity bankEntity;

	private ArrayList<LoanEntity> loanList;

	public String getCustId() {
		return custId;
	}

	public void setCustId(String custId) {
		this.custId = custId;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getAccType() {
		return accType;
	}

	public void setAccType(String accType) {
		this.accType = accType;
	}

	public int getAccBal() {
		return accBal;
	}

	public void setAccBal(int accBal) {
		this.accBal = accBal;
	}

	public int getNoOfLoans() {
		return noOfLoans;
	}

	public void setNoOfLoans(int noOfLoans) {
		this.noOfLoans = noOfLoans;
	}

	public int getCreditScore() {
		return creditScore;
	}

	public void setCreditScore(int creditScore) {
		this.creditScore = creditScore;
	}

	public int getBranchId() {
		return branchId;
	}

	public void setBranchId(int branchId) {
		this.branchId = branchId;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public BankEntity getBankEntity() {
		return bankEntity;
	}

	public void setBankEntity(BankEntity bankEntity) {
		this.bankEntity = bankEntity;
	}

	public ArrayList<LoanEntity> getLoanList() {
		return loanList;
	}

	public void setLoanList(ArrayList<LoanEntity> loanList) {
		this.loanList = loanList;
	}

	@Override
	public String toString() {
		return "CustomerEntity{" +
			(custId != null ? " custId=" + custId + "," : "") +
			(custName != null ? " custName=" + custName + "," : "") +
			(accType != null ? " accType=" + accType + "," : "") +
			(accBal != 0 ? "accBal=" + accBal + "," : "") +
			(noOfLoans != 0 ? "noOfLoans=" + noOfLoans + "," : "") +
			(creditScore != 0 ? "creditScore=" + creditScore + "," : "") +
			(branchId != 0 ? "branchId=" + branchId + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(bankEntity != null ? " bankEntity=" + bankEntity + "," : "") +
			(loanList != null ? " loanList=" + loanList + "," : "") +
			"}";
	}

}