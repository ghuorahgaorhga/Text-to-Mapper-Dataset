package com.productcatalog.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CatalogContentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int catalogEntryId;

	private int catalogLevelNumber;

	private int parentEntryId;

	private int previousEntryId;

	private int nextEntryId;

	private String catalogEntryName;

	private String productStockNumber;

	private Double priceInDollars;

	private Double priceInEuros;

	private Double priceInPounds;

	private String capacity;

	private String length;

	private String height;

	private String width;

	private CatalogStructureEntity catalogStructureEntity;

	private ArrayList<CatalogContentsAdditionalAttributesEntity> catalogContentsAdditionalAttributesList;

	public int getCatalogEntryId() {
		return catalogEntryId;
	}

	public void setCatalogEntryId(int catalogEntryId) {
		this.catalogEntryId = catalogEntryId;
	}

	public int getCatalogLevelNumber() {
		return catalogLevelNumber;
	}

	public void setCatalogLevelNumber(int catalogLevelNumber) {
		this.catalogLevelNumber = catalogLevelNumber;
	}

	public int getParentEntryId() {
		return parentEntryId;
	}

	public void setParentEntryId(int parentEntryId) {
		this.parentEntryId = parentEntryId;
	}

	public int getPreviousEntryId() {
		return previousEntryId;
	}

	public void setPreviousEntryId(int previousEntryId) {
		this.previousEntryId = previousEntryId;
	}

	public int getNextEntryId() {
		return nextEntryId;
	}

	public void setNextEntryId(int nextEntryId) {
		this.nextEntryId = nextEntryId;
	}

	public String getCatalogEntryName() {
		return catalogEntryName;
	}

	public void setCatalogEntryName(String catalogEntryName) {
		this.catalogEntryName = catalogEntryName;
	}

	public String getProductStockNumber() {
		return productStockNumber;
	}

	public void setProductStockNumber(String productStockNumber) {
		this.productStockNumber = productStockNumber;
	}

	public Double getPriceInDollars() {
		return priceInDollars;
	}

	public void setPriceInDollars(Double priceInDollars) {
		this.priceInDollars = priceInDollars;
	}

	public Double getPriceInEuros() {
		return priceInEuros;
	}

	public void setPriceInEuros(Double priceInEuros) {
		this.priceInEuros = priceInEuros;
	}

	public Double getPriceInPounds() {
		return priceInPounds;
	}

	public void setPriceInPounds(Double priceInPounds) {
		this.priceInPounds = priceInPounds;
	}

	public String getCapacity() {
		return capacity;
	}

	public void setCapacity(String capacity) {
		this.capacity = capacity;
	}

	public String getLength() {
		return length;
	}

	public void setLength(String length) {
		this.length = length;
	}

	public String getHeight() {
		return height;
	}

	public void setHeight(String height) {
		this.height = height;
	}

	public String getWidth() {
		return width;
	}

	public void setWidth(String width) {
		this.width = width;
	}

	public CatalogStructureEntity getCatalogStructureEntity() {
		return catalogStructureEntity;
	}

	public void setCatalogStructureEntity(CatalogStructureEntity catalogStructureEntity) {
		this.catalogStructureEntity = catalogStructureEntity;
	}

	public ArrayList<CatalogContentsAdditionalAttributesEntity> getCatalogContentsAdditionalAttributesList() {
		return catalogContentsAdditionalAttributesList;
	}

	public void setCatalogContentsAdditionalAttributesList(ArrayList<CatalogContentsAdditionalAttributesEntity> catalogContentsAdditionalAttributesList) {
		this.catalogContentsAdditionalAttributesList = catalogContentsAdditionalAttributesList;
	}

	@Override
	public String toString() {
		return "CatalogContentsEntity{" +
			(catalogEntryId != 0 ? "catalogEntryId=" + catalogEntryId + "," : "") +
			(catalogLevelNumber != 0 ? "catalogLevelNumber=" + catalogLevelNumber + "," : "") +
			(parentEntryId != 0 ? "parentEntryId=" + parentEntryId + "," : "") +
			(previousEntryId != 0 ? "previousEntryId=" + previousEntryId + "," : "") +
			(nextEntryId != 0 ? "nextEntryId=" + nextEntryId + "," : "") +
			(catalogEntryName != null ? " catalogEntryName=" + catalogEntryName + "," : "") +
			(productStockNumber != null ? " productStockNumber=" + productStockNumber + "," : "") +
			(priceInDollars != null ? " priceInDollars=" + priceInDollars + "," : "") +
			(priceInEuros != null ? " priceInEuros=" + priceInEuros + "," : "") +
			(priceInPounds != null ? " priceInPounds=" + priceInPounds + "," : "") +
			(capacity != null ? " capacity=" + capacity + "," : "") +
			(length != null ? " length=" + length + "," : "") +
			(height != null ? " height=" + height + "," : "") +
			(width != null ? " width=" + width + "," : "") +
			(catalogStructureEntity != null ? " catalogStructureEntity=" + catalogStructureEntity + "," : "") +
			(catalogContentsAdditionalAttributesList != null ? " catalogContentsAdditionalAttributesList=" + catalogContentsAdditionalAttributesList + "," : "") +
			"}";
	}

}