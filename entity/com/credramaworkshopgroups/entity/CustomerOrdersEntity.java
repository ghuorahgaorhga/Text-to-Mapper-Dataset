package com.credramaworkshopgroups.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomerOrdersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int orderId;

	private int customerId;

	private int storeId;

	private String orderDate;

	private String plannedDeliveryDate;

	private String actualDeliveryDate;

	private String otherOrderDetails;

	private StoresEntity storesEntity;

	private CustomersEntity customersEntity;

	private ArrayList<OrderItemsEntity> orderItemsList;

	private ArrayList<InvoicesEntity> invoicesList;

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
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

	public StoresEntity getStoresEntity() {
		return storesEntity;
	}

	public void setStoresEntity(StoresEntity storesEntity) {
		this.storesEntity = storesEntity;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	public ArrayList<OrderItemsEntity> getOrderItemsList() {
		return orderItemsList;
	}

	public void setOrderItemsList(ArrayList<OrderItemsEntity> orderItemsList) {
		this.orderItemsList = orderItemsList;
	}

	public ArrayList<InvoicesEntity> getInvoicesList() {
		return invoicesList;
	}

	public void setInvoicesList(ArrayList<InvoicesEntity> invoicesList) {
		this.invoicesList = invoicesList;
	}

	@Override
	public String toString() {
		return "CustomerOrdersEntity{" +
			(orderId != 0 ? "orderId=" + orderId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(storeId != 0 ? "storeId=" + storeId + "," : "") +
			(orderDate != null ? " orderDate=" + orderDate + "," : "") +
			(plannedDeliveryDate != null ? " plannedDeliveryDate=" + plannedDeliveryDate + "," : "") +
			(actualDeliveryDate != null ? " actualDeliveryDate=" + actualDeliveryDate + "," : "") +
			(otherOrderDetails != null ? " otherOrderDetails=" + otherOrderDetails + "," : "") +
			(storesEntity != null ? " storesEntity=" + storesEntity + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(orderItemsList != null ? " orderItemsList=" + orderItemsList + "," : "") +
			(invoicesList != null ? " invoicesList=" + invoicesList + "," : "") +
			"}";
	}

}