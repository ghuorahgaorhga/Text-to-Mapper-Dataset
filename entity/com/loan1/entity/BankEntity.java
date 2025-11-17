package com.loan1.entity;

import java.io.Serializable;

public class BankEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int branchId;

	private String bname;

	private int noOfCustomers;

	private String city;

	private String state;

	private CustomerEntity customerEntity;

	private LoanEntity loanEntity;

	public int getBranchId() {
		return branchId;
	}

	public void setBranchId(int branchId) {
		this.branchId = branchId;
	}

	public String getBname() {
		return bname;
	}

	public void setBname(String bname) {
		this.bname = bname;
	}

	public int getNoOfCustomers() {
		return noOfCustomers;
	}

	public void setNoOfCustomers(int noOfCustomers) {
		this.noOfCustomers = noOfCustomers;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public CustomerEntity getCustomerEntity() {
		return customerEntity;
	}

	public void setCustomerEntity(CustomerEntity customerEntity) {
		this.customerEntity = customerEntity;
	}

	public LoanEntity getLoanEntity() {
		return loanEntity;
	}

	public void setLoanEntity(LoanEntity loanEntity) {
		this.loanEntity = loanEntity;
	}

	@Override
	public String toString() {
		return "BankEntity{" +
			(branchId != 0 ? "branchId=" + branchId + "," : "") +
			(bname != null ? " bname=" + bname + "," : "") +
			(noOfCustomers != 0 ? "noOfCustomers=" + noOfCustomers + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(customerEntity != null ? " customerEntity=" + customerEntity + "," : "") +
			(loanEntity != null ? " loanEntity=" + loanEntity + "," : "") +
			"}";
	}

}