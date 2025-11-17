package com.departmentstore.entity;

import java.io.Serializable;

public class SupplierAddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int supplierId;

	private int addressId;

	private String dateFrom;

	private String dateTo;

	private SuppliersEntity suppliersEntity;

	private AddressesEntity addressesEntity;

	public int getSupplierId() {
		return supplierId;
	}

	public void setSupplierId(int supplierId) {
		this.supplierId = supplierId;
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(String dateFrom) {
		this.dateFrom = dateFrom;
	}

	public String getDateTo() {
		return dateTo;
	}

	public void setDateTo(String dateTo) {
		this.dateTo = dateTo;
	}

	public SuppliersEntity getSuppliersEntity() {
		return suppliersEntity;
	}

	public void setSuppliersEntity(SuppliersEntity suppliersEntity) {
		this.suppliersEntity = suppliersEntity;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	@Override
	public String toString() {
		return "SupplierAddressesEntity{" +
			(supplierId != 0 ? "supplierId=" + supplierId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(dateFrom != null ? " dateFrom=" + dateFrom + "," : "") +
			(dateTo != null ? " dateTo=" + dateTo + "," : "") +
			(suppliersEntity != null ? " suppliersEntity=" + suppliersEntity + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			"}";
	}

}