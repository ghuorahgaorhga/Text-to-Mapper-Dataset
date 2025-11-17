package com.productsforhire.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private int couponId;

	private String goodOrBadCustomer;

	private String firstName;

	private String lastName;

	private String genderMf;

	private String dateBecameCustomer;

	private String dateLastHire;

	private DiscountCouponsEntity discountCouponsEntity;

	private ArrayList<BookingsEntity> bookingsList;

	private ArrayList<PaymentsEntity> paymentsList;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getCouponId() {
		return couponId;
	}

	public void setCouponId(int couponId) {
		this.couponId = couponId;
	}

	public String getGoodOrBadCustomer() {
		return goodOrBadCustomer;
	}

	public void setGoodOrBadCustomer(String goodOrBadCustomer) {
		this.goodOrBadCustomer = goodOrBadCustomer;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getGenderMf() {
		return genderMf;
	}

	public void setGenderMf(String genderMf) {
		this.genderMf = genderMf;
	}

	public String getDateBecameCustomer() {
		return dateBecameCustomer;
	}

	public void setDateBecameCustomer(String dateBecameCustomer) {
		this.dateBecameCustomer = dateBecameCustomer;
	}

	public String getDateLastHire() {
		return dateLastHire;
	}

	public void setDateLastHire(String dateLastHire) {
		this.dateLastHire = dateLastHire;
	}

	public DiscountCouponsEntity getDiscountCouponsEntity() {
		return discountCouponsEntity;
	}

	public void setDiscountCouponsEntity(DiscountCouponsEntity discountCouponsEntity) {
		this.discountCouponsEntity = discountCouponsEntity;
	}

	public ArrayList<BookingsEntity> getBookingsList() {
		return bookingsList;
	}

	public void setBookingsList(ArrayList<BookingsEntity> bookingsList) {
		this.bookingsList = bookingsList;
	}

	public ArrayList<PaymentsEntity> getPaymentsList() {
		return paymentsList;
	}

	public void setPaymentsList(ArrayList<PaymentsEntity> paymentsList) {
		this.paymentsList = paymentsList;
	}

	@Override
	public String toString() {
		return "CustomersEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(couponId != 0 ? "couponId=" + couponId + "," : "") +
			(goodOrBadCustomer != null ? " goodOrBadCustomer=" + goodOrBadCustomer + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(genderMf != null ? " genderMf=" + genderMf + "," : "") +
			(dateBecameCustomer != null ? " dateBecameCustomer=" + dateBecameCustomer + "," : "") +
			(dateLastHire != null ? " dateLastHire=" + dateLastHire + "," : "") +
			(discountCouponsEntity != null ? " discountCouponsEntity=" + discountCouponsEntity + "," : "") +
			(bookingsList != null ? " bookingsList=" + bookingsList + "," : "") +
			(paymentsList != null ? " paymentsList=" + paymentsList + "," : "") +
			"}";
	}

}