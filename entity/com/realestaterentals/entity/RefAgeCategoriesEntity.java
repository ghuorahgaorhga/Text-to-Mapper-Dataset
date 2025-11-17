package com.realestaterentals.entity;

import java.io.Serializable;

public class RefAgeCategoriesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String ageCategoryCode;

	private String ageCategoryDescription;

	public String getAgeCategoryCode() {
		return ageCategoryCode;
	}

	public void setAgeCategoryCode(String ageCategoryCode) {
		this.ageCategoryCode = ageCategoryCode;
	}

	public String getAgeCategoryDescription() {
		return ageCategoryDescription;
	}

	public void setAgeCategoryDescription(String ageCategoryDescription) {
		this.ageCategoryDescription = ageCategoryDescription;
	}

	@Override
	public String toString() {
		return "RefAgeCategoriesEntity{" +
			(ageCategoryCode != null ? " ageCategoryCode=" + ageCategoryCode + "," : "") +
			(ageCategoryDescription != null ? " ageCategoryDescription=" + ageCategoryDescription + "," : "") +
			"}";
	}

}