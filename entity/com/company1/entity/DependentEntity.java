package com.company1.entity;

import java.io.Serializable;

public class DependentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int essn;

	private String dependentName;

	private String sex;

	private String bdate;

	private String relationship;

	public int getEssn() {
		return essn;
	}

	public void setEssn(int essn) {
		this.essn = essn;
	}

	public String getDependentName() {
		return dependentName;
	}

	public void setDependentName(String dependentName) {
		this.dependentName = dependentName;
	}

	public String getSex() {
		return sex;
	}

	public void setSex(String sex) {
		this.sex = sex;
	}

	public String getBdate() {
		return bdate;
	}

	public void setBdate(String bdate) {
		this.bdate = bdate;
	}

	public String getRelationship() {
		return relationship;
	}

	public void setRelationship(String relationship) {
		this.relationship = relationship;
	}

	@Override
	public String toString() {
		return "DependentEntity{" +
			(essn != 0 ? "essn=" + essn + "," : "") +
			(dependentName != null ? " dependentName=" + dependentName + "," : "") +
			(sex != null ? " sex=" + sex + "," : "") +
			(bdate != null ? " bdate=" + bdate + "," : "") +
			(relationship != null ? " relationship=" + relationship + "," : "") +
			"}";
	}

}