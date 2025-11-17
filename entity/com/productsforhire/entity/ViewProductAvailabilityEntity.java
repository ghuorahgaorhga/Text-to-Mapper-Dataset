package com.productsforhire.entity;

import java.io.Serializable;

public class ViewProductAvailabilityEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int productId;

	private int bookingId;

	private String statusDate;

	private String availableYn;

	private ProductsForHireEntity productsForHireEntity;

	private BookingsEntity bookingsEntity;

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getBookingId() {
		return bookingId;
	}

	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}

	public String getStatusDate() {
		return statusDate;
	}

	public void setStatusDate(String statusDate) {
		this.statusDate = statusDate;
	}

	public String getAvailableYn() {
		return availableYn;
	}

	public void setAvailableYn(String availableYn) {
		this.availableYn = availableYn;
	}

	public ProductsForHireEntity getProductsForHireEntity() {
		return productsForHireEntity;
	}

	public void setProductsForHireEntity(ProductsForHireEntity productsForHireEntity) {
		this.productsForHireEntity = productsForHireEntity;
	}

	public BookingsEntity getBookingsEntity() {
		return bookingsEntity;
	}

	public void setBookingsEntity(BookingsEntity bookingsEntity) {
		this.bookingsEntity = bookingsEntity;
	}

	@Override
	public String toString() {
		return "ViewProductAvailabilityEntity{" +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(bookingId != 0 ? "bookingId=" + bookingId + "," : "") +
			(statusDate != null ? " statusDate=" + statusDate + "," : "") +
			(availableYn != null ? " availableYn=" + availableYn + "," : "") +
			(productsForHireEntity != null ? " productsForHireEntity=" + productsForHireEntity + "," : "") +
			(bookingsEntity != null ? " bookingsEntity=" + bookingsEntity + "," : "") +
			"}";
	}

}