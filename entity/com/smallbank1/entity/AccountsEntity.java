package com.smallbank1.entity;

import java.io.Serializable;

public class AccountsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private long custid;

	private String name;

	private SavingsEntity savingsEntity;

	private CheckingEntity checkingEntity;

	public long getCustid() {
		return custid;
	}

	public void setCustid(long custid) {
		this.custid = custid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public SavingsEntity getSavingsEntity() {
		return savingsEntity;
	}

	public void setSavingsEntity(SavingsEntity savingsEntity) {
		this.savingsEntity = savingsEntity;
	}

	public CheckingEntity getCheckingEntity() {
		return checkingEntity;
	}

	public void setCheckingEntity(CheckingEntity checkingEntity) {
		this.checkingEntity = checkingEntity;
	}

	@Override
	public String toString() {
		return "AccountsEntity{" +
			(custid != 0 ? "custid=" + custid + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(savingsEntity != null ? " savingsEntity=" + savingsEntity + "," : "") +
			(checkingEntity != null ? " checkingEntity=" + checkingEntity + "," : "") +
			"}";
	}

}