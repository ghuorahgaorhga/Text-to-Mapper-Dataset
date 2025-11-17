package com.productcatalog.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CatalogStructureEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int catalogLevelNumber;

	private int catalogId;

	private String catalogLevelName;

	private CatalogsEntity catalogsEntity;

	private ArrayList<CatalogContentsEntity> catalogContentsList;

	private ArrayList<CatalogContentsAdditionalAttributesEntity> catalogContentsAdditionalAttributesList;

	public int getCatalogLevelNumber() {
		return catalogLevelNumber;
	}

	public void setCatalogLevelNumber(int catalogLevelNumber) {
		this.catalogLevelNumber = catalogLevelNumber;
	}

	public int getCatalogId() {
		return catalogId;
	}

	public void setCatalogId(int catalogId) {
		this.catalogId = catalogId;
	}

	public String getCatalogLevelName() {
		return catalogLevelName;
	}

	public void setCatalogLevelName(String catalogLevelName) {
		this.catalogLevelName = catalogLevelName;
	}

	public CatalogsEntity getCatalogsEntity() {
		return catalogsEntity;
	}

	public void setCatalogsEntity(CatalogsEntity catalogsEntity) {
		this.catalogsEntity = catalogsEntity;
	}

	public ArrayList<CatalogContentsEntity> getCatalogContentsList() {
		return catalogContentsList;
	}

	public void setCatalogContentsList(ArrayList<CatalogContentsEntity> catalogContentsList) {
		this.catalogContentsList = catalogContentsList;
	}

	public ArrayList<CatalogContentsAdditionalAttributesEntity> getCatalogContentsAdditionalAttributesList() {
		return catalogContentsAdditionalAttributesList;
	}

	public void setCatalogContentsAdditionalAttributesList(ArrayList<CatalogContentsAdditionalAttributesEntity> catalogContentsAdditionalAttributesList) {
		this.catalogContentsAdditionalAttributesList = catalogContentsAdditionalAttributesList;
	}

	@Override
	public String toString() {
		return "CatalogStructureEntity{" +
			(catalogLevelNumber != 0 ? "catalogLevelNumber=" + catalogLevelNumber + "," : "") +
			(catalogId != 0 ? "catalogId=" + catalogId + "," : "") +
			(catalogLevelName != null ? " catalogLevelName=" + catalogLevelName + "," : "") +
			(catalogsEntity != null ? " catalogsEntity=" + catalogsEntity + "," : "") +
			(catalogContentsList != null ? " catalogContentsList=" + catalogContentsList + "," : "") +
			(catalogContentsAdditionalAttributesList != null ? " catalogContentsAdditionalAttributesList=" + catalogContentsAdditionalAttributesList + "," : "") +
			"}";
	}

}