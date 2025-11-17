package com.browserweb.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class WebClientAcceleratorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private String operatingSystem;

	private String client;

	private String connection;

	private ArrayList<AcceleratorCompatibleBrowserEntity> acceleratorCompatibleBrowserList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getOperatingSystem() {
		return operatingSystem;
	}

	public void setOperatingSystem(String operatingSystem) {
		this.operatingSystem = operatingSystem;
	}

	public String getClient() {
		return client;
	}

	public void setClient(String client) {
		this.client = client;
	}

	public String getConnection() {
		return connection;
	}

	public void setConnection(String connection) {
		this.connection = connection;
	}

	public ArrayList<AcceleratorCompatibleBrowserEntity> getAcceleratorCompatibleBrowserList() {
		return acceleratorCompatibleBrowserList;
	}

	public void setAcceleratorCompatibleBrowserList(ArrayList<AcceleratorCompatibleBrowserEntity> acceleratorCompatibleBrowserList) {
		this.acceleratorCompatibleBrowserList = acceleratorCompatibleBrowserList;
	}

	@Override
	public String toString() {
		return "WebClientAcceleratorEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(operatingSystem != null ? " operatingSystem=" + operatingSystem + "," : "") +
			(client != null ? " client=" + client + "," : "") +
			(connection != null ? " connection=" + connection + "," : "") +
			(acceleratorCompatibleBrowserList != null ? " acceleratorCompatibleBrowserList=" + acceleratorCompatibleBrowserList + "," : "") +
			"}";
	}

}