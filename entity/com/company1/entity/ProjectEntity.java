package com.company1.entity;

import java.io.Serializable;

public class ProjectEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String pname;

	private int pnumber;

	private String plocation;

	private int dnum;

	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public int getPnumber() {
		return pnumber;
	}

	public void setPnumber(int pnumber) {
		this.pnumber = pnumber;
	}

	public String getPlocation() {
		return plocation;
	}

	public void setPlocation(String plocation) {
		this.plocation = plocation;
	}

	public int getDnum() {
		return dnum;
	}

	public void setDnum(int dnum) {
		this.dnum = dnum;
	}

	@Override
	public String toString() {
		return "ProjectEntity{" +
			(pname != null ? " pname=" + pname + "," : "") +
			(pnumber != 0 ? "pnumber=" + pnumber + "," : "") +
			(plocation != null ? " plocation=" + plocation + "," : "") +
			(dnum != 0 ? "dnum=" + dnum + "," : "") +
			"}";
	}

}