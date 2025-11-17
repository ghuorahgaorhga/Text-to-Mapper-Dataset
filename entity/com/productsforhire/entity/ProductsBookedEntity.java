package com.productsforhire.entity;

import java.io.Serializable;

public class ProductsBookedEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int bookingId;

	private int productId;

	private String returnedYn;

	private String returnedLateYn;

	private int bookedCount;

	private float bookedAmount;

	private ProductsForHireEntity productsForHireEntity;

	private BookingsEntity bookingsEntity;

	public int getBookingId() {
		return bookingId;
	}

	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getReturnedYn() {
		return returnedYn;
	}

	public void setReturnedYn(String returnedYn) {
		this.returnedYn = returnedYn;
	}

	public String getReturnedLateYn() {
		return returnedLateYn;
	}

	public void setReturnedLateYn(String returnedLateYn) {
		this.returnedLateYn = returnedLateYn;
	}

	public int getBookedCount() {
		return bookedCount;
	}

	public void setBookedCount(int bookedCount) {
		this.bookedCount = bookedCount;
	}

	public float getBookedAmount() {
		return bookedAmount;
	}

	public void setBookedAmount(float bookedAmount) {
		this.bookedAmount = bookedAmount;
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
		return "ProductsBookedEntity{" +
			(bookingId != 0 ? "bookingId=" + bookingId + "," : "") +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(returnedYn != null ? " returnedYn=" + returnedYn + "," : "") +
			(returnedLateYn != null ? " returnedLateYn=" + returnedLateYn + "," : "") +
			(bookedCount != 0 ? "bookedCount=" + bookedCount + "," : "") +
			(bookedAmount != 0.0 ? "bookedAmount=" + bookedAmount + "," : "") +
			(productsForHireEntity != null ? " productsForHireEntity=" + productsForHireEntity + "," : "") +
			(bookingsEntity != null ? " bookingsEntity=" + bookingsEntity + "," : "") +
			"}";
	}

}