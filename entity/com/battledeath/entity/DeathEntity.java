package com.battledeath.entity;

import java.io.Serializable;

public class DeathEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int causedByShipId;

	private int id;

	private String note;

	private int killed;

	private int injured;

	private ShipEntity shipEntity;

	public int getCausedByShipId() {
		return causedByShipId;
	}

	public void setCausedByShipId(int causedByShipId) {
		this.causedByShipId = causedByShipId;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public int getKilled() {
		return killed;
	}

	public void setKilled(int killed) {
		this.killed = killed;
	}

	public int getInjured() {
		return injured;
	}

	public void setInjured(int injured) {
		this.injured = injured;
	}

	public ShipEntity getShipEntity() {
		return shipEntity;
	}

	public void setShipEntity(ShipEntity shipEntity) {
		this.shipEntity = shipEntity;
	}

	@Override
	public String toString() {
		return "DeathEntity{" +
			(causedByShipId != 0 ? "causedByShipId=" + causedByShipId + "," : "") +
			(id != 0 ? "id=" + id + "," : "") +
			(note != null ? " note=" + note + "," : "") +
			(killed != 0 ? "killed=" + killed + "," : "") +
			(injured != 0 ? "injured=" + injured + "," : "") +
			(shipEntity != null ? " shipEntity=" + shipEntity + "," : "") +
			"}";
	}

}