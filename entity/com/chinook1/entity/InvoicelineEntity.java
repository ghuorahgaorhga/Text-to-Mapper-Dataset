package com.chinook1.entity;

import java.io.Serializable;

public class InvoicelineEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int invoiceLineId;

	private int invoiceId;

	private int trackId;

	private Double unitPrice;

	private int quantity;

	private TrackEntity trackEntity;

	private InvoiceEntity invoiceEntity;

	public int getInvoiceLineId() {
		return invoiceLineId;
	}

	public void setInvoiceLineId(int invoiceLineId) {
		this.invoiceLineId = invoiceLineId;
	}

	public int getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}

	public int getTrackId() {
		return trackId;
	}

	public void setTrackId(int trackId) {
		this.trackId = trackId;
	}

	public Double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(Double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public TrackEntity getTrackEntity() {
		return trackEntity;
	}

	public void setTrackEntity(TrackEntity trackEntity) {
		this.trackEntity = trackEntity;
	}

	public InvoiceEntity getInvoiceEntity() {
		return invoiceEntity;
	}

	public void setInvoiceEntity(InvoiceEntity invoiceEntity) {
		this.invoiceEntity = invoiceEntity;
	}

	@Override
	public String toString() {
		return "InvoicelineEntity{" +
			(invoiceLineId != 0 ? "invoiceLineId=" + invoiceLineId + "," : "") +
			(invoiceId != 0 ? "invoiceId=" + invoiceId + "," : "") +
			(trackId != 0 ? "trackId=" + trackId + "," : "") +
			(unitPrice != null ? " unitPrice=" + unitPrice + "," : "") +
			(quantity != 0 ? "quantity=" + quantity + "," : "") +
			(trackEntity != null ? " trackEntity=" + trackEntity + "," : "") +
			(invoiceEntity != null ? " invoiceEntity=" + invoiceEntity + "," : "") +
			"}";
	}

}