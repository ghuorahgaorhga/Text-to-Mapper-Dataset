package com.employeehireevaluation.entity;

import java.io.Serializable;

public class HiringEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int shopId;

	private int employeeId;

	private String startFrom;

	private boolean isFullTime;

	private EmployeeEntity employeeEntity;

	private ShopEntity shopEntity;

	public int getShopId() {
		return shopId;
	}

	public void setShopId(int shopId) {
		this.shopId = shopId;
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getStartFrom() {
		return startFrom;
	}

	public void setStartFrom(String startFrom) {
		this.startFrom = startFrom;
	}

	public boolean getIsFullTime() {
		return isFullTime;
	}

	public void setIsFullTime(boolean isFullTime) {
		this.isFullTime = isFullTime;
	}

	public EmployeeEntity getEmployeeEntity() {
		return employeeEntity;
	}

	public void setEmployeeEntity(EmployeeEntity employeeEntity) {
		this.employeeEntity = employeeEntity;
	}

	public ShopEntity getShopEntity() {
		return shopEntity;
	}

	public void setShopEntity(ShopEntity shopEntity) {
		this.shopEntity = shopEntity;
	}

	@Override
	public String toString() {
		return "HiringEntity{" +
			(shopId != 0 ? "shopId=" + shopId + "," : "") +
			(employeeId != 0 ? "employeeId=" + employeeId + "," : "") +
			(startFrom != null ? " startFrom=" + startFrom + "," : "") +
			(isFullTime != false ? "isFullTime=" + isFullTime + "," : "") +
			(employeeEntity != null ? " employeeEntity=" + employeeEntity + "," : "") +
			(shopEntity != null ? " shopEntity=" + shopEntity + "," : "") +
			"}";
	}

}