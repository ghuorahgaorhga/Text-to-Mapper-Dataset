package com.book1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class OrdersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String idOrder;

	private String idClient;

	private String dateOrder;

	private String dateExped;

	private ArrayList<BooksOrderEntity> booksOrderList;

	private ClientEntity clientEntity;

	public String getIdOrder() {
		return idOrder;
	}

	public void setIdOrder(String idOrder) {
		this.idOrder = idOrder;
	}

	public String getIdClient() {
		return idClient;
	}

	public void setIdClient(String idClient) {
		this.idClient = idClient;
	}

	public String getDateOrder() {
		return dateOrder;
	}

	public void setDateOrder(String dateOrder) {
		this.dateOrder = dateOrder;
	}

	public String getDateExped() {
		return dateExped;
	}

	public void setDateExped(String dateExped) {
		this.dateExped = dateExped;
	}

	public ArrayList<BooksOrderEntity> getBooksOrderList() {
		return booksOrderList;
	}

	public void setBooksOrderList(ArrayList<BooksOrderEntity> booksOrderList) {
		this.booksOrderList = booksOrderList;
	}

	public ClientEntity getClientEntity() {
		return clientEntity;
	}

	public void setClientEntity(ClientEntity clientEntity) {
		this.clientEntity = clientEntity;
	}

	@Override
	public String toString() {
		return "OrdersEntity{" +
			(idOrder != null ? " idOrder=" + idOrder + "," : "") +
			(idClient != null ? " idClient=" + idClient + "," : "") +
			(dateOrder != null ? " dateOrder=" + dateOrder + "," : "") +
			(dateExped != null ? " dateExped=" + dateExped + "," : "") +
			(booksOrderList != null ? " booksOrderList=" + booksOrderList + "," : "") +
			(clientEntity != null ? " clientEntity=" + clientEntity + "," : "") +
			"}";
	}

}