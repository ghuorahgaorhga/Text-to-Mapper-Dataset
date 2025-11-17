package com.productcatalog.entity;

import java.io.Serializable;

public class CatalogContentsAdditionalAttributesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int catalogEntryId;

	private int catalogLevelNumber;

	private int attributeId;

	private String attributeValue;

	private CatalogStructureEntity catalogStructureEntity;

	private CatalogContentsEntity catalogContentsEntity;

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

	public int getAttributeId() {
		return attributeId;
	}

	public void setAttributeId(int attributeId) {
		this.attributeId = attributeId;
	}

	public String getAttributeValue() {
		return attributeValue;
	}

	public void setAttributeValue(String attributeValue) {
		this.attributeValue = attributeValue;
	}

	public CatalogStructureEntity getCatalogStructureEntity() {
		return catalogStructureEntity;
	}

	public void setCatalogStructureEntity(CatalogStructureEntity catalogStructureEntity) {
		this.catalogStructureEntity = catalogStructureEntity;
	}

	public CatalogContentsEntity getCatalogContentsEntity() {
		return catalogContentsEntity;
	}

	public void setCatalogContentsEntity(CatalogContentsEntity catalogContentsEntity) {
		this.catalogContentsEntity = catalogContentsEntity;
	}

	@Override
	public String toString() {
		return "CatalogContentsAdditionalAttributesEntity{" +
			(catalogEntryId != 0 ? "catalogEntryId=" + catalogEntryId + "," : "") +
			(catalogLevelNumber != 0 ? "catalogLevelNumber=" + catalogLevelNumber + "," : "") +
			(attributeId != 0 ? "attributeId=" + attributeId + "," : "") +
			(attributeValue != null ? " attributeValue=" + attributeValue + "," : "") +
			(catalogStructureEntity != null ? " catalogStructureEntity=" + catalogStructureEntity + "," : "") +
			(catalogContentsEntity != null ? " catalogContentsEntity=" + catalogContentsEntity + "," : "") +
			"}";
	}

}