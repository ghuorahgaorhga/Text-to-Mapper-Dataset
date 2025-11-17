package com.manufactory1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ManufacturersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int code;

	private String name;

	private String headquarter;

	private String founder;

	private Double revenue;

	private ArrayList<ProductsEntity> productsList;

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getHeadquarter() {
		return headquarter;
	}

	public void setHeadquarter(String headquarter) {
		this.headquarter = headquarter;
	}

	public String getFounder() {
		return founder;
	}

	public void setFounder(String founder) {
		this.founder = founder;
	}

	public Double getRevenue() {
		return revenue;
	}

	public void setRevenue(Double revenue) {
		this.revenue = revenue;
	}

	public ArrayList<ProductsEntity> getProductsList() {
		return productsList;
	}

	public void setProductsList(ArrayList<ProductsEntity> productsList) {
		this.productsList = productsList;
	}

	@Override
	public String toString() {
		return "ManufacturersEntity{" +
			(code != 0 ? "code=" + code + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(headquarter != null ? " headquarter=" + headquarter + "," : "") +
			(founder != null ? " founder=" + founder + "," : "") +
			(revenue != null ? " revenue=" + revenue + "," : "") +
			(productsList != null ? " productsList=" + productsList + "," : "") +
			"}";
	}

}