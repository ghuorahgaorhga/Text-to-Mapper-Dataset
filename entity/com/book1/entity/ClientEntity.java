package com.book1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ClientEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String idClient;

	private String name;

	private String address;

	private String numCC;

	private ArrayList<OrdersEntity> ordersList;

	public String getIdClient() {
		return idClient;
	}

	public void setIdClient(String idClient) {
		this.idClient = idClient;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getNumCC() {
		return numCC;
	}

	public void setNumCC(String numCC) {
		this.numCC = numCC;
	}

	public ArrayList<OrdersEntity> getOrdersList() {
		return ordersList;
	}

	public void setOrdersList(ArrayList<OrdersEntity> ordersList) {
		this.ordersList = ordersList;
	}

	@Override
	public String toString() {
		return "ClientEntity{" +
			(idClient != null ? " idClient=" + idClient + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(address != null ? " address=" + address + "," : "") +
			(numCC != null ? " numCC=" + numCC + "," : "") +
			(ordersList != null ? " ordersList=" + ordersList + "," : "") +
			"}";
	}

}