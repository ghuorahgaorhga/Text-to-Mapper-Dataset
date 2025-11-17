package com.smallbank1.entity;

import java.io.Serializable;

public class CheckingEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private long custid;

	private float balance;

	private AccountsEntity accountsEntity;

	public long getCustid() {
		return custid;
	}

	public void setCustid(long custid) {
		this.custid = custid;
	}

	public float getBalance() {
		return balance;
	}

	public void setBalance(float balance) {
		this.balance = balance;
	}

	public AccountsEntity getAccountsEntity() {
		return accountsEntity;
	}

	public void setAccountsEntity(AccountsEntity accountsEntity) {
		this.accountsEntity = accountsEntity;
	}

	@Override
	public String toString() {
		return "CheckingEntity{" +
			(custid != 0 ? "custid=" + custid + "," : "") +
			(balance != 0.0 ? "balance=" + balance + "," : "") +
			(accountsEntity != null ? " accountsEntity=" + accountsEntity + "," : "") +
			"}";
	}

}