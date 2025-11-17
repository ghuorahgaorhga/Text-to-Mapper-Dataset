package com.customercomplaints.entity;

import java.io.Serializable;

public class ComplaintsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int complaintId;

	private int productId;

	private int customerId;

	private String complaintOutcomeCode;

	private String complaintStatusCode;

	private String complaintTypeCode;

	private String dateComplaintRaised;

	private String dateComplaintClosed;

	private int staffId;

	private CustomersEntity customersEntity;

	private ProductsEntity productsEntity;

	private StaffEntity staffEntity;

	public int getComplaintId() {
		return complaintId;
	}

	public void setComplaintId(int complaintId) {
		this.complaintId = complaintId;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getComplaintOutcomeCode() {
		return complaintOutcomeCode;
	}

	public void setComplaintOutcomeCode(String complaintOutcomeCode) {
		this.complaintOutcomeCode = complaintOutcomeCode;
	}

	public String getComplaintStatusCode() {
		return complaintStatusCode;
	}

	public void setComplaintStatusCode(String complaintStatusCode) {
		this.complaintStatusCode = complaintStatusCode;
	}

	public String getComplaintTypeCode() {
		return complaintTypeCode;
	}

	public void setComplaintTypeCode(String complaintTypeCode) {
		this.complaintTypeCode = complaintTypeCode;
	}

	public String getDateComplaintRaised() {
		return dateComplaintRaised;
	}

	public void setDateComplaintRaised(String dateComplaintRaised) {
		this.dateComplaintRaised = dateComplaintRaised;
	}

	public String getDateComplaintClosed() {
		return dateComplaintClosed;
	}

	public void setDateComplaintClosed(String dateComplaintClosed) {
		this.dateComplaintClosed = dateComplaintClosed;
	}

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	public ProductsEntity getProductsEntity() {
		return productsEntity;
	}

	public void setProductsEntity(ProductsEntity productsEntity) {
		this.productsEntity = productsEntity;
	}

	public StaffEntity getStaffEntity() {
		return staffEntity;
	}

	public void setStaffEntity(StaffEntity staffEntity) {
		this.staffEntity = staffEntity;
	}

	@Override
	public String toString() {
		return "ComplaintsEntity{" +
			(complaintId != 0 ? "complaintId=" + complaintId + "," : "") +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(complaintOutcomeCode != null ? " complaintOutcomeCode=" + complaintOutcomeCode + "," : "") +
			(complaintStatusCode != null ? " complaintStatusCode=" + complaintStatusCode + "," : "") +
			(complaintTypeCode != null ? " complaintTypeCode=" + complaintTypeCode + "," : "") +
			(dateComplaintRaised != null ? " dateComplaintRaised=" + dateComplaintRaised + "," : "") +
			(dateComplaintClosed != null ? " dateComplaintClosed=" + dateComplaintClosed + "," : "") +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(productsEntity != null ? " productsEntity=" + productsEntity + "," : "") +
			(staffEntity != null ? " staffEntity=" + staffEntity + "," : "") +
			"}";
	}

}