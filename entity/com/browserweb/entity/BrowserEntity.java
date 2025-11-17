package com.browserweb.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BrowserEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private Double marketShare;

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

	public Double getMarketShare() {
		return marketShare;
	}

	public void setMarketShare(Double marketShare) {
		this.marketShare = marketShare;
	}

	public ArrayList<AcceleratorCompatibleBrowserEntity> getAcceleratorCompatibleBrowserList() {
		return acceleratorCompatibleBrowserList;
	}

	public void setAcceleratorCompatibleBrowserList(ArrayList<AcceleratorCompatibleBrowserEntity> acceleratorCompatibleBrowserList) {
		this.acceleratorCompatibleBrowserList = acceleratorCompatibleBrowserList;
	}

	@Override
	public String toString() {
		return "BrowserEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(marketShare != null ? " marketShare=" + marketShare + "," : "") +
			(acceleratorCompatibleBrowserList != null ? " acceleratorCompatibleBrowserList=" + acceleratorCompatibleBrowserList + "," : "") +
			"}";
	}

}