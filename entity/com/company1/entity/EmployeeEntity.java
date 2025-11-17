package com.company1.entity;

import java.io.Serializable;

public class EmployeeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String fname;

	private String minit;

	private String lname;

	private int ssn;

	private String bdate;

	private String address;

	private String sex;

	private int salary;

	private int superSsn;

	private int dno;

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getMinit() {
		return minit;
	}

	public void setMinit(String minit) {
		this.minit = minit;
	}

	public String getLname() {
		return lname;
	}

	public void setLname(String lname) {
		this.lname = lname;
	}

	public int getSsn() {
		return ssn;
	}

	public void setSsn(int ssn) {
		this.ssn = ssn;
	}

	public String getBdate() {
		return bdate;
	}

	public void setBdate(String bdate) {
		this.bdate = bdate;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getSex() {
		return sex;
	}

	public void setSex(String sex) {
		this.sex = sex;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public int getSuperSsn() {
		return superSsn;
	}

	public void setSuperSsn(int superSsn) {
		this.superSsn = superSsn;
	}

	public int getDno() {
		return dno;
	}

	public void setDno(int dno) {
		this.dno = dno;
	}

	@Override
	public String toString() {
		return "EmployeeEntity{" +
			(fname != null ? " fname=" + fname + "," : "") +
			(minit != null ? " minit=" + minit + "," : "") +
			(lname != null ? " lname=" + lname + "," : "") +
			(ssn != 0 ? "ssn=" + ssn + "," : "") +
			(bdate != null ? " bdate=" + bdate + "," : "") +
			(address != null ? " address=" + address + "," : "") +
			(sex != null ? " sex=" + sex + "," : "") +
			(salary != 0 ? "salary=" + salary + "," : "") +
			(superSsn != 0 ? "superSsn=" + superSsn + "," : "") +
			(dno != 0 ? "dno=" + dno + "," : "") +
			"}";
	}

}