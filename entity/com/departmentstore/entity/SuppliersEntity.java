package com.departmentstore.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class SuppliersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int supplierId;

	private String supplierName;

	private String supplierPhone;

	private ArrayList<SupplierAddressesEntity> supplierAddressesList;

	private ArrayList<ProductSuppliersEntity> productSuppliersList;

	public int getSupplierId() {
		return supplierId;
	}

	public void setSupplierId(int supplierId) {
		this.supplierId = supplierId;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public String getSupplierPhone() {
		return supplierPhone;
	}

	public void setSupplierPhone(String supplierPhone) {
		this.supplierPhone = supplierPhone;
	}

	public ArrayList<SupplierAddressesEntity> getSupplierAddressesList() {
		return supplierAddressesList;
	}

	public void setSupplierAddressesList(ArrayList<SupplierAddressesEntity> supplierAddressesList) {
		this.supplierAddressesList = supplierAddressesList;
	}

	public ArrayList<ProductSuppliersEntity> getProductSuppliersList() {
		return productSuppliersList;
	}

	public void setProductSuppliersList(ArrayList<ProductSuppliersEntity> productSuppliersList) {
		this.productSuppliersList = productSuppliersList;
	}

	@Override
	public String toString() {
		return "SuppliersEntity{" +
			(supplierId != 0 ? "supplierId=" + supplierId + "," : "") +
			(supplierName != null ? " supplierName=" + supplierName + "," : "") +
			(supplierPhone != null ? " supplierPhone=" + supplierPhone + "," : "") +
			(supplierAddressesList != null ? " supplierAddressesList=" + supplierAddressesList + "," : "") +
			(productSuppliersList != null ? " productSuppliersList=" + productSuppliersList + "," : "") +
			"}";
	}

}