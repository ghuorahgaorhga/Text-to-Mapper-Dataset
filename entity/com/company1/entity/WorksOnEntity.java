package com.company1.entity;

import java.io.Serializable;

public class WorksOnEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int essn;

	private int pno;

	private Double hours;

	public int getEssn() {
		return essn;
	}

	public void setEssn(int essn) {
		this.essn = essn;
	}

	public int getPno() {
		return pno;
	}

	public void setPno(int pno) {
		this.pno = pno;
	}

	public Double getHours() {
		return hours;
	}

	public void setHours(Double hours) {
		this.hours = hours;
	}

	@Override
	public String toString() {
		return "WorksOnEntity{" +
			(essn != 0 ? "essn=" + essn + "," : "") +
			(pno != 0 ? "pno=" + pno + "," : "") +
			(hours != null ? " hours=" + hours + "," : "") +
			"}";
	}

}