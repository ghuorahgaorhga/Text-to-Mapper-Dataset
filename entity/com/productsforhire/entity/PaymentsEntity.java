package com.productsforhire.entity;

import java.io.Serializable;

public class PaymentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int paymentId;

	private int bookingId;

	private int customerId;

	private String paymentTypeCode;

	private String amountPaidInFullYn;

	private String paymentDate;

	private Double amountDue;

	private Double amountPaid;

	private CustomersEntity customersEntity;

	private BookingsEntity bookingsEntity;

	public int getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(int paymentId) {
		this.paymentId = paymentId;
	}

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

	public String getPaymentTypeCode() {
		return paymentTypeCode;
	}

	public void setPaymentTypeCode(String paymentTypeCode) {
		this.paymentTypeCode = paymentTypeCode;
	}

	public String getAmountPaidInFullYn() {
		return amountPaidInFullYn;
	}

	public void setAmountPaidInFullYn(String amountPaidInFullYn) {
		this.amountPaidInFullYn = amountPaidInFullYn;
	}

	public String getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(String paymentDate) {
		this.paymentDate = paymentDate;
	}

	public Double getAmountDue() {
		return amountDue;
	}

	public void setAmountDue(Double amountDue) {
		this.amountDue = amountDue;
	}

	public Double getAmountPaid() {
		return amountPaid;
	}

	public void setAmountPaid(Double amountPaid) {
		this.amountPaid = amountPaid;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	public BookingsEntity getBookingsEntity() {
		return bookingsEntity;
	}

	public void setBookingsEntity(BookingsEntity bookingsEntity) {
		this.bookingsEntity = bookingsEntity;
	}

	@Override
	public String toString() {
		return "PaymentsEntity{" +
			(paymentId != 0 ? "paymentId=" + paymentId + "," : "") +
			(bookingId != 0 ? "bookingId=" + bookingId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(paymentTypeCode != null ? " paymentTypeCode=" + paymentTypeCode + "," : "") +
			(amountPaidInFullYn != null ? " amountPaidInFullYn=" + amountPaidInFullYn + "," : "") +
			(paymentDate != null ? " paymentDate=" + paymentDate + "," : "") +
			(amountDue != null ? " amountDue=" + amountDue + "," : "") +
			(amountPaid != null ? " amountPaid=" + amountPaid + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(bookingsEntity != null ? " bookingsEntity=" + bookingsEntity + "," : "") +
			"}";
	}

}