package com.yelp.entity;

import java.io.Serializable;

public class CheckinEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int cid;

	private String businessId;

	private int count;

	private String day;

	private BusinessEntity businessEntity;

	public int getCid() {
		return cid;
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public String getBusinessId() {
		return businessId;
	}

	public void setBusinessId(String businessId) {
		this.businessId = businessId;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public String getDay() {
		return day;
	}

	public void setDay(String day) {
		this.day = day;
	}

	public BusinessEntity getBusinessEntity() {
		return businessEntity;
	}

	public void setBusinessEntity(BusinessEntity businessEntity) {
		this.businessEntity = businessEntity;
	}

	@Override
	public String toString() {
		return "CheckinEntity{" +
			(cid != 0 ? "cid=" + cid + "," : "") +
			(businessId != null ? " businessId=" + businessId + "," : "") +
			(count != 0 ? "count=" + count + "," : "") +
			(day != null ? " day=" + day + "," : "") +
			(businessEntity != null ? " businessEntity=" + businessEntity + "," : "") +
			"}";
	}

}