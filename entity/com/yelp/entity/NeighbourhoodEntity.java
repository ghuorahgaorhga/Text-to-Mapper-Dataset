package com.yelp.entity;

import java.io.Serializable;

public class NeighbourhoodEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String businessId;

	private String neighbourhoodName;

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

	public String getNeighbourhoodName() {
		return neighbourhoodName;
	}

	public void setNeighbourhoodName(String neighbourhoodName) {
		this.neighbourhoodName = neighbourhoodName;
	}

	public BusinessEntity getBusinessEntity() {
		return businessEntity;
	}

	public void setBusinessEntity(BusinessEntity businessEntity) {
		this.businessEntity = businessEntity;
	}

	@Override
	public String toString() {
		return "NeighbourhoodEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(businessId != null ? " businessId=" + businessId + "," : "") +
			(neighbourhoodName != null ? " neighbourhoodName=" + neighbourhoodName + "," : "") +
			(businessEntity != null ? " businessEntity=" + businessEntity + "," : "") +
			"}";
	}

}