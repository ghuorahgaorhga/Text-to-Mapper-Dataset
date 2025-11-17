package com.phone1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ScreenModeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double graphicsMode;

	private String charCells;

	private String pixels;

	private Double hardwareColours;

	private Double usedKb;

	private String map;

	private String type;

	private ArrayList<PhoneEntity> phoneList;

	public Double getGraphicsMode() {
		return graphicsMode;
	}

	public void setGraphicsMode(Double graphicsMode) {
		this.graphicsMode = graphicsMode;
	}

	public String getCharCells() {
		return charCells;
	}

	public void setCharCells(String charCells) {
		this.charCells = charCells;
	}

	public String getPixels() {
		return pixels;
	}

	public void setPixels(String pixels) {
		this.pixels = pixels;
	}

	public Double getHardwareColours() {
		return hardwareColours;
	}

	public void setHardwareColours(Double hardwareColours) {
		this.hardwareColours = hardwareColours;
	}

	public Double getUsedKb() {
		return usedKb;
	}

	public void setUsedKb(Double usedKb) {
		this.usedKb = usedKb;
	}

	public String getMap() {
		return map;
	}

	public void setMap(String map) {
		this.map = map;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public ArrayList<PhoneEntity> getPhoneList() {
		return phoneList;
	}

	public void setPhoneList(ArrayList<PhoneEntity> phoneList) {
		this.phoneList = phoneList;
	}

	@Override
	public String toString() {
		return "ScreenModeEntity{" +
			(graphicsMode != null ? " graphicsMode=" + graphicsMode + "," : "") +
			(charCells != null ? " charCells=" + charCells + "," : "") +
			(pixels != null ? " pixels=" + pixels + "," : "") +
			(hardwareColours != null ? " hardwareColours=" + hardwareColours + "," : "") +
			(usedKb != null ? " usedKb=" + usedKb + "," : "") +
			(map != null ? " map=" + map + "," : "") +
			(type != null ? " type=" + type + "," : "") +
			(phoneList != null ? " phoneList=" + phoneList + "," : "") +
			"}";
	}

}