package com.battledeath.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ShipEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int lostInBattle;

	private int id;

	private String name;

	private String tonnage;

	private String shipType;

	private String location;

	private String dispositionOfShip;

	private BattleEntity battleEntity;

	private ArrayList<DeathEntity> deathList;

	public int getLostInBattle() {
		return lostInBattle;
	}

	public void setLostInBattle(int lostInBattle) {
		this.lostInBattle = lostInBattle;
	}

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

	public String getTonnage() {
		return tonnage;
	}

	public void setTonnage(String tonnage) {
		this.tonnage = tonnage;
	}

	public String getShipType() {
		return shipType;
	}

	public void setShipType(String shipType) {
		this.shipType = shipType;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getDispositionOfShip() {
		return dispositionOfShip;
	}

	public void setDispositionOfShip(String dispositionOfShip) {
		this.dispositionOfShip = dispositionOfShip;
	}

	public BattleEntity getBattleEntity() {
		return battleEntity;
	}

	public void setBattleEntity(BattleEntity battleEntity) {
		this.battleEntity = battleEntity;
	}

	public ArrayList<DeathEntity> getDeathList() {
		return deathList;
	}

	public void setDeathList(ArrayList<DeathEntity> deathList) {
		this.deathList = deathList;
	}

	@Override
	public String toString() {
		return "ShipEntity{" +
			(lostInBattle != 0 ? "lostInBattle=" + lostInBattle + "," : "") +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(tonnage != null ? " tonnage=" + tonnage + "," : "") +
			(shipType != null ? " shipType=" + shipType + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(dispositionOfShip != null ? " dispositionOfShip=" + dispositionOfShip + "," : "") +
			(battleEntity != null ? " battleEntity=" + battleEntity + "," : "") +
			(deathList != null ? " deathList=" + deathList + "," : "") +
			"}";
	}

}