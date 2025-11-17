package com.college3.entity;

import java.io.Serializable;

public class MinorInEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stuID;

	private int dNO;

	public int getStuID() {
		return stuID;
	}

	public void setStuID(int stuID) {
		this.stuID = stuID;
	}

	public int getDNO() {
		return dNO;
	}

	public void setDNO(int dNO) {
		this.dNO = dNO;
	}

	@Override
	public String toString() {
		return "MinorInEntity{" +
			(stuID != 0 ? "stuID=" + stuID + "," : "") +
			(dNO != 0 ? "dNO=" + dNO + "," : "") +
			"}";
	}

}