package com.manufactory1.entity;

import java.io.Serializable;

public class ProductsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int code;

	private String name;

	private Double price;

	private int manufacturer;

	private ManufacturersEntity manufacturersEntity;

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

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public int getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(int manufacturer) {
		this.manufacturer = manufacturer;
	}

	public ManufacturersEntity getManufacturersEntity() {
		return manufacturersEntity;
	}

	public void setManufacturersEntity(ManufacturersEntity manufacturersEntity) {
		this.manufacturersEntity = manufacturersEntity;
	}

	@Override
	public String toString() {
		return "ProductsEntity{" +
			(code != 0 ? "code=" + code + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(price != null ? " price=" + price + "," : "") +
			(manufacturer != 0 ? "manufacturer=" + manufacturer + "," : "") +
			(manufacturersEntity != null ? " manufacturersEntity=" + manufacturersEntity + "," : "") +
			"}";
	}

}