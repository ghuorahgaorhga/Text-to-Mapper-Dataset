package com.solvencyii.entity;

import java.io.Serializable;

public class ProductsInEventsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int productInEventId;

	private int eventId;

	private int productId;

	private ProductsEntity productsEntity;

	private EventsEntity eventsEntity;

	public int getProductInEventId() {
		return productInEventId;
	}

	public void setProductInEventId(int productInEventId) {
		this.productInEventId = productInEventId;
	}

	public int getEventId() {
		return eventId;
	}

	public void setEventId(int eventId) {
		this.eventId = eventId;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public ProductsEntity getProductsEntity() {
		return productsEntity;
	}

	public void setProductsEntity(ProductsEntity productsEntity) {
		this.productsEntity = productsEntity;
	}

	public EventsEntity getEventsEntity() {
		return eventsEntity;
	}

	public void setEventsEntity(EventsEntity eventsEntity) {
		this.eventsEntity = eventsEntity;
	}

	@Override
	public String toString() {
		return "ProductsInEventsEntity{" +
			(productInEventId != 0 ? "productInEventId=" + productInEventId + "," : "") +
			(eventId != 0 ? "eventId=" + eventId + "," : "") +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(productsEntity != null ? " productsEntity=" + productsEntity + "," : "") +
			(eventsEntity != null ? " eventsEntity=" + eventsEntity + "," : "") +
			"}";
	}

}