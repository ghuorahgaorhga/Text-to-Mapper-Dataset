package com.productsforhire.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BookingsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int bookingId;

	private int customerId;

	private String bookingStatusCode;

	private String returnedDamagedYn;

	private String bookingStartDate;

	private String bookingEndDate;

	private String countHired;

	private Double amountPayable;

	private Double amountOfDiscount;

	private Double amountOutstanding;

	private Double amountOfRefund;

	private CustomersEntity customersEntity;

	private ArrayList<PaymentsEntity> paymentsList;

	private ArrayList<ProductsBookedEntity> productsBookedList;

	private ArrayList<ViewProductAvailabilityEntity> viewProductAvailabilityList;

	public int getBookingId() {
		return bookingId;
	}

	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getBookingStatusCode() {
		return bookingStatusCode;
	}

	public void setBookingStatusCode(String bookingStatusCode) {
		this.bookingStatusCode = bookingStatusCode;
	}

	public String getReturnedDamagedYn() {
		return returnedDamagedYn;
	}

	public void setReturnedDamagedYn(String returnedDamagedYn) {
		this.returnedDamagedYn = returnedDamagedYn;
	}

	public String getBookingStartDate() {
		return bookingStartDate;
	}

	public void setBookingStartDate(String bookingStartDate) {
		this.bookingStartDate = bookingStartDate;
	}

	public String getBookingEndDate() {
		return bookingEndDate;
	}

	public void setBookingEndDate(String bookingEndDate) {
		this.bookingEndDate = bookingEndDate;
	}

	public String getCountHired() {
		return countHired;
	}

	public void setCountHired(String countHired) {
		this.countHired = countHired;
	}

	public Double getAmountPayable() {
		return amountPayable;
	}

	public void setAmountPayable(Double amountPayable) {
		this.amountPayable = amountPayable;
	}

	public Double getAmountOfDiscount() {
		return amountOfDiscount;
	}

	public void setAmountOfDiscount(Double amountOfDiscount) {
		this.amountOfDiscount = amountOfDiscount;
	}

	public Double getAmountOutstanding() {
		return amountOutstanding;
	}

	public void setAmountOutstanding(Double amountOutstanding) {
		this.amountOutstanding = amountOutstanding;
	}

	public Double getAmountOfRefund() {
		return amountOfRefund;
	}

	public void setAmountOfRefund(Double amountOfRefund) {
		this.amountOfRefund = amountOfRefund;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	public ArrayList<PaymentsEntity> getPaymentsList() {
		return paymentsList;
	}

	public void setPaymentsList(ArrayList<PaymentsEntity> paymentsList) {
		this.paymentsList = paymentsList;
	}

	public ArrayList<ProductsBookedEntity> getProductsBookedList() {
		return productsBookedList;
	}

	public void setProductsBookedList(ArrayList<ProductsBookedEntity> productsBookedList) {
		this.productsBookedList = productsBookedList;
	}

	public ArrayList<ViewProductAvailabilityEntity> getViewProductAvailabilityList() {
		return viewProductAvailabilityList;
	}

	public void setViewProductAvailabilityList(ArrayList<ViewProductAvailabilityEntity> viewProductAvailabilityList) {
		this.viewProductAvailabilityList = viewProductAvailabilityList;
	}

	@Override
	public String toString() {
		return "BookingsEntity{" +
			(bookingId != 0 ? "bookingId=" + bookingId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(bookingStatusCode != null ? " bookingStatusCode=" + bookingStatusCode + "," : "") +
			(returnedDamagedYn != null ? " returnedDamagedYn=" + returnedDamagedYn + "," : "") +
			(bookingStartDate != null ? " bookingStartDate=" + bookingStartDate + "," : "") +
			(bookingEndDate != null ? " bookingEndDate=" + bookingEndDate + "," : "") +
			(countHired != null ? " countHired=" + countHired + "," : "") +
			(amountPayable != null ? " amountPayable=" + amountPayable + "," : "") +
			(amountOfDiscount != null ? " amountOfDiscount=" + amountOfDiscount + "," : "") +
			(amountOutstanding != null ? " amountOutstanding=" + amountOutstanding + "," : "") +
			(amountOfRefund != null ? " amountOfRefund=" + amountOfRefund + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(paymentsList != null ? " paymentsList=" + paymentsList + "," : "") +
			(productsBookedList != null ? " productsBookedList=" + productsBookedList + "," : "") +
			(viewProductAvailabilityList != null ? " viewProductAvailabilityList=" + viewProductAvailabilityList + "," : "") +
			"}";
	}

}