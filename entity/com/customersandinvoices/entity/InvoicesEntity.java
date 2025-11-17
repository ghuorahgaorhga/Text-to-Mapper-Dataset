package com.customersandinvoices.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class InvoicesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int invoiceNumber;

	private int orderId;

	private String invoiceDate;

	private OrdersEntity ordersEntity;

	private ArrayList<FinancialTransactionsEntity> financialTransactionsList;

	private ArrayList<InvoiceLineItemsEntity> invoiceLineItemsList;

	public int getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(int invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public OrdersEntity getOrdersEntity() {
		return ordersEntity;
	}

	public void setOrdersEntity(OrdersEntity ordersEntity) {
		this.ordersEntity = ordersEntity;
	}

	public ArrayList<FinancialTransactionsEntity> getFinancialTransactionsList() {
		return financialTransactionsList;
	}

	public void setFinancialTransactionsList(ArrayList<FinancialTransactionsEntity> financialTransactionsList) {
		this.financialTransactionsList = financialTransactionsList;
	}

	public ArrayList<InvoiceLineItemsEntity> getInvoiceLineItemsList() {
		return invoiceLineItemsList;
	}

	public void setInvoiceLineItemsList(ArrayList<InvoiceLineItemsEntity> invoiceLineItemsList) {
		this.invoiceLineItemsList = invoiceLineItemsList;
	}

	@Override
	public String toString() {
		return "InvoicesEntity{" +
			(invoiceNumber != 0 ? "invoiceNumber=" + invoiceNumber + "," : "") +
			(orderId != 0 ? "orderId=" + orderId + "," : "") +
			(invoiceDate != null ? " invoiceDate=" + invoiceDate + "," : "") +
			(ordersEntity != null ? " ordersEntity=" + ordersEntity + "," : "") +
			(financialTransactionsList != null ? " financialTransactionsList=" + financialTransactionsList + "," : "") +
			(invoiceLineItemsList != null ? " invoiceLineItemsList=" + invoiceLineItemsList + "," : "") +
			"}";
	}

}