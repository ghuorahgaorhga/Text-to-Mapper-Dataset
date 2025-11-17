package com.realestaterentals.entity;

import java.io.Serializable;

public class RefUserCategoriesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String userCategoryCode;

	private String userCategoryDescription;

	public String getUserCategoryCode() {
		return userCategoryCode;
	}

	public void setUserCategoryCode(String userCategoryCode) {
		this.userCategoryCode = userCategoryCode;
	}

	public String getUserCategoryDescription() {
		return userCategoryDescription;
	}

	public void setUserCategoryDescription(String userCategoryDescription) {
		this.userCategoryDescription = userCategoryDescription;
	}

	@Override
	public String toString() {
		return "RefUserCategoriesEntity{" +
			(userCategoryCode != null ? " userCategoryCode=" + userCategoryCode + "," : "") +
			(userCategoryDescription != null ? " userCategoryDescription=" + userCategoryDescription + "," : "") +
			"}";
	}

}