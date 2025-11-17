package com.wrestler.entity;

import java.io.Serializable;

public class WrestlerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int wrestlerId;

	private String name;

	private String reign;

	private String daysHeld;

	private String location;

	private String event;

	private EliminationEntity eliminationEntity;

	public int getWrestlerId() {
		return wrestlerId;
	}

	public void setWrestlerId(int wrestlerId) {
		this.wrestlerId = wrestlerId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getReign() {
		return reign;
	}

	public void setReign(String reign) {
		this.reign = reign;
	}

	public String getDaysHeld() {
		return daysHeld;
	}

	public void setDaysHeld(String daysHeld) {
		this.daysHeld = daysHeld;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getEvent() {
		return event;
	}

	public void setEvent(String event) {
		this.event = event;
	}

	public EliminationEntity getEliminationEntity() {
		return eliminationEntity;
	}

	public void setEliminationEntity(EliminationEntity eliminationEntity) {
		this.eliminationEntity = eliminationEntity;
	}

	@Override
	public String toString() {
		return "WrestlerEntity{" +
			(wrestlerId != 0 ? "wrestlerId=" + wrestlerId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(reign != null ? " reign=" + reign + "," : "") +
			(daysHeld != null ? " daysHeld=" + daysHeld + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(event != null ? " event=" + event + "," : "") +
			(eliminationEntity != null ? " eliminationEntity=" + eliminationEntity + "," : "") +
			"}";
	}

}