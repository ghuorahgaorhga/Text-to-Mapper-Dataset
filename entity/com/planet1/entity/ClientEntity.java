package com.planet1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ClientEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int accountNumber;

	private String name;

	private ArrayList<PackageEntity> packageList;

	public int getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<PackageEntity> getPackageList() {
		return packageList;
	}

	public void setPackageList(ArrayList<PackageEntity> packageList) {
		this.packageList = packageList;
	}

	@Override
	public String toString() {
		return "ClientEntity{" +
			(accountNumber != 0 ? "accountNumber=" + accountNumber + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(packageList != null ? " packageList=" + packageList + "," : "") +
			"}";
	}

}