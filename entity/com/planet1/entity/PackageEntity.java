package com.planet1.entity;

import java.io.Serializable;

public class PackageEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int shipment;

	private int packageNumber;

	private String contents;

	private Double weight;

	private int sender;

	private int recipient;

	private ClientEntity clientEntity;

	private ShipmentEntity shipmentEntity;

	public int getShipment() {
		return shipment;
	}

	public void setShipment(int shipment) {
		this.shipment = shipment;
	}

	public int getPackageNumber() {
		return packageNumber;
	}

	public void setPackageNumber(int packageNumber) {
		this.packageNumber = packageNumber;
	}

	public String getContents() {
		return contents;
	}

	public void setContents(String contents) {
		this.contents = contents;
	}

	public Double getWeight() {
		return weight;
	}

	public void setWeight(Double weight) {
		this.weight = weight;
	}

	public int getSender() {
		return sender;
	}

	public void setSender(int sender) {
		this.sender = sender;
	}

	public int getRecipient() {
		return recipient;
	}

	public void setRecipient(int recipient) {
		this.recipient = recipient;
	}

	public ClientEntity getClientEntity() {
		return clientEntity;
	}

	public void setClientEntity(ClientEntity clientEntity) {
		this.clientEntity = clientEntity;
	}

	public ShipmentEntity getShipmentEntity() {
		return shipmentEntity;
	}

	public void setShipmentEntity(ShipmentEntity shipmentEntity) {
		this.shipmentEntity = shipmentEntity;
	}

	@Override
	public String toString() {
		return "PackageEntity{" +
			(shipment != 0 ? "shipment=" + shipment + "," : "") +
			(packageNumber != 0 ? "packageNumber=" + packageNumber + "," : "") +
			(contents != null ? " contents=" + contents + "," : "") +
			(weight != null ? " weight=" + weight + "," : "") +
			(sender != 0 ? "sender=" + sender + "," : "") +
			(recipient != 0 ? "recipient=" + recipient + "," : "") +
			(clientEntity != null ? " clientEntity=" + clientEntity + "," : "") +
			(shipmentEntity != null ? " shipmentEntity=" + shipmentEntity + "," : "") +
			"}";
	}

}