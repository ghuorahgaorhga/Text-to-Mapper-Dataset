package com.credramaworkshopgroups.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BookingsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int bookingId;

	private int customerId;

	private String workshopGroupId;

	private String statusCode;

	private int storeId;

	private String orderDate;

	private String plannedDeliveryDate;

	private String actualDeliveryDate;

	private String otherOrderDetails;

	private DramaWorkshopGroupsEntity dramaWorkshopGroupsEntity;

	private ClientsEntity clientsEntity;

	private ArrayList<PerformersEntity> performersList;

	private ArrayList<InvoicesEntity> invoicesList;

	private ArrayList<ServicesEntity> servicesList;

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

	public String getWorkshopGroupId() {
		return workshopGroupId;
	}

	public void setWorkshopGroupId(String workshopGroupId) {
		this.workshopGroupId = workshopGroupId;
	}

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public int getStoreId() {
		return storeId;
	}

	public void setStoreId(int storeId) {
		this.storeId = storeId;
	}

	public String getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}

	public String getPlannedDeliveryDate() {
		return plannedDeliveryDate;
	}

	public void setPlannedDeliveryDate(String plannedDeliveryDate) {
		this.plannedDeliveryDate = plannedDeliveryDate;
	}

	public String getActualDeliveryDate() {
		return actualDeliveryDate;
	}

	public void setActualDeliveryDate(String actualDeliveryDate) {
		this.actualDeliveryDate = actualDeliveryDate;
	}

	public String getOtherOrderDetails() {
		return otherOrderDetails;
	}

	public void setOtherOrderDetails(String otherOrderDetails) {
		this.otherOrderDetails = otherOrderDetails;
	}

	public DramaWorkshopGroupsEntity getDramaWorkshopGroupsEntity() {
		return dramaWorkshopGroupsEntity;
	}

	public void setDramaWorkshopGroupsEntity(DramaWorkshopGroupsEntity dramaWorkshopGroupsEntity) {
		this.dramaWorkshopGroupsEntity = dramaWorkshopGroupsEntity;
	}

	public ClientsEntity getClientsEntity() {
		return clientsEntity;
	}

	public void setClientsEntity(ClientsEntity clientsEntity) {
		this.clientsEntity = clientsEntity;
	}

	public ArrayList<PerformersEntity> getPerformersList() {
		return performersList;
	}

	public void setPerformersList(ArrayList<PerformersEntity> performersList) {
		this.performersList = performersList;
	}

	public ArrayList<InvoicesEntity> getInvoicesList() {
		return invoicesList;
	}

	public void setInvoicesList(ArrayList<InvoicesEntity> invoicesList) {
		this.invoicesList = invoicesList;
	}

	public ArrayList<ServicesEntity> getServicesList() {
		return servicesList;
	}

	public void setServicesList(ArrayList<ServicesEntity> servicesList) {
		this.servicesList = servicesList;
	}

	@Override
	public String toString() {
		return "BookingsEntity{" +
			(bookingId != 0 ? "bookingId=" + bookingId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(workshopGroupId != null ? " workshopGroupId=" + workshopGroupId + "," : "") +
			(statusCode != null ? " statusCode=" + statusCode + "," : "") +
			(storeId != 0 ? "storeId=" + storeId + "," : "") +
			(orderDate != null ? " orderDate=" + orderDate + "," : "") +
			(plannedDeliveryDate != null ? " plannedDeliveryDate=" + plannedDeliveryDate + "," : "") +
			(actualDeliveryDate != null ? " actualDeliveryDate=" + actualDeliveryDate + "," : "") +
			(otherOrderDetails != null ? " otherOrderDetails=" + otherOrderDetails + "," : "") +
			(dramaWorkshopGroupsEntity != null ? " dramaWorkshopGroupsEntity=" + dramaWorkshopGroupsEntity + "," : "") +
			(clientsEntity != null ? " clientsEntity=" + clientsEntity + "," : "") +
			(performersList != null ? " performersList=" + performersList + "," : "") +
			(invoicesList != null ? " invoicesList=" + invoicesList + "," : "") +
			(servicesList != null ? " servicesList=" + servicesList + "," : "") +
			"}";
	}

}