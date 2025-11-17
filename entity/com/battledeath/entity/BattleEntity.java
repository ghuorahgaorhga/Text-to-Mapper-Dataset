package com.battledeath.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BattleEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String name;

	private String date;

	private String bulgarianCommander;

	private String latinCommander;

	private String result;

	private ArrayList<ShipEntity> shipList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getBulgarianCommander() {
		return bulgarianCommander;
	}

	public void setBulgarianCommander(String bulgarianCommander) {
		this.bulgarianCommander = bulgarianCommander;
	}

	public String getLatinCommander() {
		return latinCommander;
	}

	public void setLatinCommander(String latinCommander) {
		this.latinCommander = latinCommander;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public ArrayList<ShipEntity> getShipList() {
		return shipList;
	}

	public void setShipList(ArrayList<ShipEntity> shipList) {
		this.shipList = shipList;
	}

	@Override
	public String toString() {
		return "BattleEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(bulgarianCommander != null ? " bulgarianCommander=" + bulgarianCommander + "," : "") +
			(latinCommander != null ? " latinCommander=" + latinCommander + "," : "") +
			(result != null ? " result=" + result + "," : "") +
			(shipList != null ? " shipList=" + shipList + "," : "") +
			"}";
	}

}