package com.productcatalog.entity;

import java.io.Serializable;

public class CatalogsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int catalogId;

	private String catalogName;

	private String catalogPublisher;

	private String dateOfPublication;

	private String dateOfLatestRevision;

	private CatalogStructureEntity catalogStructureEntity;

	public int getCatalogId() {
		return catalogId;
	}

	public void setCatalogId(int catalogId) {
		this.catalogId = catalogId;
	}

	public String getCatalogName() {
		return catalogName;
	}

	public void setCatalogName(String catalogName) {
		this.catalogName = catalogName;
	}

	public String getCatalogPublisher() {
		return catalogPublisher;
	}

	public void setCatalogPublisher(String catalogPublisher) {
		this.catalogPublisher = catalogPublisher;
	}

	public String getDateOfPublication() {
		return dateOfPublication;
	}

	public void setDateOfPublication(String dateOfPublication) {
		this.dateOfPublication = dateOfPublication;
	}

	public String getDateOfLatestRevision() {
		return dateOfLatestRevision;
	}

	public void setDateOfLatestRevision(String dateOfLatestRevision) {
		this.dateOfLatestRevision = dateOfLatestRevision;
	}

	public CatalogStructureEntity getCatalogStructureEntity() {
		return catalogStructureEntity;
	}

	public void setCatalogStructureEntity(CatalogStructureEntity catalogStructureEntity) {
		this.catalogStructureEntity = catalogStructureEntity;
	}

	@Override
	public String toString() {
		return "CatalogsEntity{" +
			(catalogId != 0 ? "catalogId=" + catalogId + "," : "") +
			(catalogName != null ? " catalogName=" + catalogName + "," : "") +
			(catalogPublisher != null ? " catalogPublisher=" + catalogPublisher + "," : "") +
			(dateOfPublication != null ? " dateOfPublication=" + dateOfPublication + "," : "") +
			(dateOfLatestRevision != null ? " dateOfLatestRevision=" + dateOfLatestRevision + "," : "") +
			(catalogStructureEntity != null ? " catalogStructureEntity=" + catalogStructureEntity + "," : "") +
			"}";
	}

}