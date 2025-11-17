package com.productsgencharacteristics.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProductsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int productId;

	private String colorCode;

	private String productCategoryCode;

	private String productName;

	private String typicalBuyingPrice;

	private String typicalSellingPrice;

	private String productDescription;

	private String otherProductDetails;

	private RefColorsEntity refColorsEntity;

	private RefProductCategoriesEntity refProductCategoriesEntity;

	private ArrayList<ProductCharacteristicsEntity> productCharacteristicsList;

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getColorCode() {
		return colorCode;
	}

	public void setColorCode(String colorCode) {
		this.colorCode = colorCode;
	}

	public String getProductCategoryCode() {
		return productCategoryCode;
	}

	public void setProductCategoryCode(String productCategoryCode) {
		this.productCategoryCode = productCategoryCode;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getTypicalBuyingPrice() {
		return typicalBuyingPrice;
	}

	public void setTypicalBuyingPrice(String typicalBuyingPrice) {
		this.typicalBuyingPrice = typicalBuyingPrice;
	}

	public String getTypicalSellingPrice() {
		return typicalSellingPrice;
	}

	public void setTypicalSellingPrice(String typicalSellingPrice) {
		this.typicalSellingPrice = typicalSellingPrice;
	}

	public String getProductDescription() {
		return productDescription;
	}

	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}

	public String getOtherProductDetails() {
		return otherProductDetails;
	}

	public void setOtherProductDetails(String otherProductDetails) {
		this.otherProductDetails = otherProductDetails;
	}

	public RefColorsEntity getRefColorsEntity() {
		return refColorsEntity;
	}

	public void setRefColorsEntity(RefColorsEntity refColorsEntity) {
		this.refColorsEntity = refColorsEntity;
	}

	public RefProductCategoriesEntity getRefProductCategoriesEntity() {
		return refProductCategoriesEntity;
	}

	public void setRefProductCategoriesEntity(RefProductCategoriesEntity refProductCategoriesEntity) {
		this.refProductCategoriesEntity = refProductCategoriesEntity;
	}

	public ArrayList<ProductCharacteristicsEntity> getProductCharacteristicsList() {
		return productCharacteristicsList;
	}

	public void setProductCharacteristicsList(ArrayList<ProductCharacteristicsEntity> productCharacteristicsList) {
		this.productCharacteristicsList = productCharacteristicsList;
	}

	@Override
	public String toString() {
		return "ProductsEntity{" +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(colorCode != null ? " colorCode=" + colorCode + "," : "") +
			(productCategoryCode != null ? " productCategoryCode=" + productCategoryCode + "," : "") +
			(productName != null ? " productName=" + productName + "," : "") +
			(typicalBuyingPrice != null ? " typicalBuyingPrice=" + typicalBuyingPrice + "," : "") +
			(typicalSellingPrice != null ? " typicalSellingPrice=" + typicalSellingPrice + "," : "") +
			(productDescription != null ? " productDescription=" + productDescription + "," : "") +
			(otherProductDetails != null ? " otherProductDetails=" + otherProductDetails + "," : "") +
			(refColorsEntity != null ? " refColorsEntity=" + refColorsEntity + "," : "") +
			(refProductCategoriesEntity != null ? " refProductCategoriesEntity=" + refProductCategoriesEntity + "," : "") +
			(productCharacteristicsList != null ? " productCharacteristicsList=" + productCharacteristicsList + "," : "") +
			"}";
	}

}