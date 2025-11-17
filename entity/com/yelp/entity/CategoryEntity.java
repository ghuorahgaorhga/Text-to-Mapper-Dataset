package com.yelp.entity;

import java.io.Serializable;

public class CategoryEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String businessId;

	private String categoryName;

	private BusinessEntity businessEntity;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBusinessId() {
		return businessId;
	}

	public void setBusinessId(String businessId) {
		this.businessId = businessId;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public BusinessEntity getBusinessEntity() {
		return businessEntity;
	}

	public void setBusinessEntity(BusinessEntity businessEntity) {
		this.businessEntity = businessEntity;
	}

	@Override
	public String toString() {
		return "CategoryEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(businessId != null ? " businessId=" + businessId + "," : "") +
			(categoryName != null ? " categoryName=" + categoryName + "," : "") +
			(businessEntity != null ? " businessEntity=" + businessEntity + "," : "") +
			"}";
	}

}