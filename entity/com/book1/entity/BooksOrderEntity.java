package com.book1.entity;

import java.io.Serializable;

public class BooksOrderEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String iSBN;

	private String idOrder;

	private Double amount;

	private OrdersEntity ordersEntity;

	private BookEntity bookEntity;

	public String getISBN() {
		return iSBN;
	}

	public void setISBN(String iSBN) {
		this.iSBN = iSBN;
	}

	public String getIdOrder() {
		return idOrder;
	}

	public void setIdOrder(String idOrder) {
		this.idOrder = idOrder;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public OrdersEntity getOrdersEntity() {
		return ordersEntity;
	}

	public void setOrdersEntity(OrdersEntity ordersEntity) {
		this.ordersEntity = ordersEntity;
	}

	public BookEntity getBookEntity() {
		return bookEntity;
	}

	public void setBookEntity(BookEntity bookEntity) {
		this.bookEntity = bookEntity;
	}

	@Override
	public String toString() {
		return "BooksOrderEntity{" +
			(iSBN != null ? " iSBN=" + iSBN + "," : "") +
			(idOrder != null ? " idOrder=" + idOrder + "," : "") +
			(amount != null ? " amount=" + amount + "," : "") +
			(ordersEntity != null ? " ordersEntity=" + ordersEntity + "," : "") +
			(bookEntity != null ? " bookEntity=" + bookEntity + "," : "") +
			"}";
	}

}