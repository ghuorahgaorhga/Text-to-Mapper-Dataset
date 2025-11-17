package com.credramaworkshopgroups.entity;

import java.io.Serializable;

public class PerformersInBookingsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int orderId;

	private int performerId;

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getPerformerId() {
		return performerId;
	}

	public void setPerformerId(int performerId) {
		this.performerId = performerId;
	}

	@Override
	public String toString() {
		return "PerformersInBookingsEntity{" +
			(orderId != 0 ? "orderId=" + orderId + "," : "") +
			(performerId != 0 ? "performerId=" + performerId + "," : "") +
			"}";
	}

}