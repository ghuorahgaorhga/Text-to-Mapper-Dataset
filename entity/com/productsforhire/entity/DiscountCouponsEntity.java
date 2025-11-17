package com.productsforhire.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DiscountCouponsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int couponId;

	private String dateIssued;

	private Double couponAmount;

	private ArrayList<CustomersEntity> customersList;

	public int getCouponId() {
		return couponId;
	}

	public void setCouponId(int couponId) {
		this.couponId = couponId;
	}

	public String getDateIssued() {
		return dateIssued;
	}

	public void setDateIssued(String dateIssued) {
		this.dateIssued = dateIssued;
	}

	public Double getCouponAmount() {
		return couponAmount;
	}

	public void setCouponAmount(Double couponAmount) {
		this.couponAmount = couponAmount;
	}

	public ArrayList<CustomersEntity> getCustomersList() {
		return customersList;
	}

	public void setCustomersList(ArrayList<CustomersEntity> customersList) {
		this.customersList = customersList;
	}

	@Override
	public String toString() {
		return "DiscountCouponsEntity{" +
			(couponId != 0 ? "couponId=" + couponId + "," : "") +
			(dateIssued != null ? " dateIssued=" + dateIssued + "," : "") +
			(couponAmount != null ? " couponAmount=" + couponAmount + "," : "") +
			(customersList != null ? " customersList=" + customersList + "," : "") +
			"}";
	}

}