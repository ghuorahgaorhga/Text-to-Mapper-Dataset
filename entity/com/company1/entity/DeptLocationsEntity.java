package com.company1.entity;

import java.io.Serializable;

public class DeptLocationsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int dnumber;

	private String dlocation;

	public int getDnumber() {
		return dnumber;
	}

	public void setDnumber(int dnumber) {
		this.dnumber = dnumber;
	}

	public String getDlocation() {
		return dlocation;
	}

	public void setDlocation(String dlocation) {
		this.dlocation = dlocation;
	}

	@Override
	public String toString() {
		return "DeptLocationsEntity{" +
			(dnumber != 0 ? "dnumber=" + dnumber + "," : "") +
			(dlocation != null ? " dlocation=" + dlocation + "," : "") +
			"}";
	}

}