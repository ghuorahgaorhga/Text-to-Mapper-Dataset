package com.productsgencharacteristics.entity;

import java.io.Serializable;

public class ProductCharacteristicsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int productId;

	private int characteristicId;

	private String productCharacteristicValue;

	private ProductsEntity productsEntity;

	private CharacteristicsEntity characteristicsEntity;

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getCharacteristicId() {
		return characteristicId;
	}

	public void setCharacteristicId(int characteristicId) {
		this.characteristicId = characteristicId;
	}

	public String getProductCharacteristicValue() {
		return productCharacteristicValue;
	}

	public void setProductCharacteristicValue(String productCharacteristicValue) {
		this.productCharacteristicValue = productCharacteristicValue;
	}

	public ProductsEntity getProductsEntity() {
		return productsEntity;
	}

	public void setProductsEntity(ProductsEntity productsEntity) {
		this.productsEntity = productsEntity;
	}

	public CharacteristicsEntity getCharacteristicsEntity() {
		return characteristicsEntity;
	}

	public void setCharacteristicsEntity(CharacteristicsEntity characteristicsEntity) {
		this.characteristicsEntity = characteristicsEntity;
	}

	@Override
	public String toString() {
		return "ProductCharacteristicsEntity{" +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(characteristicId != 0 ? "characteristicId=" + characteristicId + "," : "") +
			(productCharacteristicValue != null ? " productCharacteristicValue=" + productCharacteristicValue + "," : "") +
			(productsEntity != null ? " productsEntity=" + productsEntity + "," : "") +
			(characteristicsEntity != null ? " characteristicsEntity=" + characteristicsEntity + "," : "") +
			"}";
	}

}