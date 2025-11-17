package com.store1.entity;

import java.io.Serializable;

public class InvoiceLinesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private int invoiceId;

	private int trackId;

	private Double unitPrice;

	private int quantity;

	private TracksEntity tracksEntity;

	private InvoicesEntity invoicesEntity;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public TracksEntity getTracksEntity() {
		return tracksEntity;
	}

	public void setTracksEntity(TracksEntity tracksEntity) {
		this.tracksEntity = tracksEntity;
	}

	public InvoicesEntity getInvoicesEntity() {
		return invoicesEntity;
	}

	public void setInvoicesEntity(InvoicesEntity invoicesEntity) {
		this.invoicesEntity = invoicesEntity;
	}

	@Override
	public String toString() {
		return "InvoiceLinesEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(invoiceId != 0 ? "invoiceId=" + invoiceId + "," : "") +
			(trackId != 0 ? "trackId=" + trackId + "," : "") +
			(unitPrice != null ? " unitPrice=" + unitPrice + "," : "") +
			(quantity != 0 ? "quantity=" + quantity + "," : "") +
			(tracksEntity != null ? " tracksEntity=" + tracksEntity + "," : "") +
			(invoicesEntity != null ? " invoicesEntity=" + invoicesEntity + "," : "") +
			"}";
	}

}