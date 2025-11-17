package com.company1.entity;

import java.io.Serializable;

public class DepartmentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String dname;

	private int dnumber;

	private int mgrSsn;

	private String mgrStartDate;

	public String getDname() {
		return dname;
	}

	public void setDname(String dname) {
		this.dname = dname;
	}

	public int getDnumber() {
		return dnumber;
	}

	public void setDnumber(int dnumber) {
		this.dnumber = dnumber;
	}

	public int getMgrSsn() {
		return mgrSsn;
	}

	public void setMgrSsn(int mgrSsn) {
		this.mgrSsn = mgrSsn;
	}

	public String getMgrStartDate() {
		return mgrStartDate;
	}

	public void setMgrStartDate(String mgrStartDate) {
		this.mgrStartDate = mgrStartDate;
	}

	@Override
	public String toString() {
		return "DepartmentEntity{" +
			(dname != null ? " dname=" + dname + "," : "") +
			(dnumber != 0 ? "dnumber=" + dnumber + "," : "") +
			(mgrSsn != 0 ? "mgrSsn=" + mgrSsn + "," : "") +
			(mgrStartDate != null ? " mgrStartDate=" + mgrStartDate + "," : "") +
			"}";
	}

}