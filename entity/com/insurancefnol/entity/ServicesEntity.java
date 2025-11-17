package com.insurancefnol.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ServicesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int serviceId;

	private String serviceName;

	private ArrayList<FirstNotificationOfLossEntity> firstNotificationOfLossList;

	public int getServiceId() {
		return serviceId;
	}

	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public ArrayList<FirstNotificationOfLossEntity> getFirstNotificationOfLossList() {
		return firstNotificationOfLossList;
	}

	public void setFirstNotificationOfLossList(ArrayList<FirstNotificationOfLossEntity> firstNotificationOfLossList) {
		this.firstNotificationOfLossList = firstNotificationOfLossList;
	}

	@Override
	public String toString() {
		return "ServicesEntity{" +
			(serviceId != 0 ? "serviceId=" + serviceId + "," : "") +
			(serviceName != null ? " serviceName=" + serviceName + "," : "") +
			(firstNotificationOfLossList != null ? " firstNotificationOfLossList=" + firstNotificationOfLossList + "," : "") +
			"}";
	}

}