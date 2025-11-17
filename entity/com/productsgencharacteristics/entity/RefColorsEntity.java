package com.productsgencharacteristics.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefColorsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String colorCode;

	private String colorDescription;

	private ArrayList<ProductsEntity> productsList;

	public String getColorCode() {
		return colorCode;
	}

	public void setColorCode(String colorCode) {
		this.colorCode = colorCode;
	}

	public String getColorDescription() {
		return colorDescription;
	}

	public void setColorDescription(String colorDescription) {
		this.colorDescription = colorDescription;
	}

	public ArrayList<ProductsEntity> getProductsList() {
		return productsList;
	}

	public void setProductsList(ArrayList<ProductsEntity> productsList) {
		this.productsList = productsList;
	}

	@Override
	public String toString() {
		return "RefColorsEntity{" +
			(colorCode != null ? " colorCode=" + colorCode + "," : "") +
			(colorDescription != null ? " colorDescription=" + colorDescription + "," : "") +
			(productsList != null ? " productsList=" + productsList + "," : "") +
			"}";
	}

}