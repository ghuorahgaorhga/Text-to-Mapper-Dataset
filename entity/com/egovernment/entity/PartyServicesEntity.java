package com.egovernment.entity;

import java.io.Serializable;

public class PartyServicesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int bookingId;

	private int customerId;

	private int serviceId;

	private String serviceDatetime;

	private String bookingMadeDate;

	private PartiesEntity partiesEntity;

	private ServicesEntity servicesEntity;

	public int getBookingId() {
		return bookingId;
	}

	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getServiceId() {
		return serviceId;
	}

	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}

	public String getServiceDatetime() {
		return serviceDatetime;
	}

	public void setServiceDatetime(String serviceDatetime) {
		this.serviceDatetime = serviceDatetime;
	}

	public String getBookingMadeDate() {
		return bookingMadeDate;
	}

	public void setBookingMadeDate(String bookingMadeDate) {
		this.bookingMadeDate = bookingMadeDate;
	}

	public PartiesEntity getPartiesEntity() {
		return partiesEntity;
	}

	public void setPartiesEntity(PartiesEntity partiesEntity) {
		this.partiesEntity = partiesEntity;
	}

	public ServicesEntity getServicesEntity() {
		return servicesEntity;
	}

	public void setServicesEntity(ServicesEntity servicesEntity) {
		this.servicesEntity = servicesEntity;
	}

	@Override
	public String toString() {
		return "PartyServicesEntity{" +
			(bookingId != 0 ? "bookingId=" + bookingId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(serviceId != 0 ? "serviceId=" + serviceId + "," : "") +
			(serviceDatetime != null ? " serviceDatetime=" + serviceDatetime + "," : "") +
			(bookingMadeDate != null ? " bookingMadeDate=" + bookingMadeDate + "," : "") +
			(partiesEntity != null ? " partiesEntity=" + partiesEntity + "," : "") +
			(servicesEntity != null ? " servicesEntity=" + servicesEntity + "," : "") +
			"}";
	}

}