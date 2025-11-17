package com.productsgencharacteristics.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefCharacteristicTypesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String characteristicTypeCode;

	private String characteristicTypeDescription;

	private ArrayList<CharacteristicsEntity> characteristicsList;

	public String getCharacteristicTypeCode() {
		return characteristicTypeCode;
	}

	public void setCharacteristicTypeCode(String characteristicTypeCode) {
		this.characteristicTypeCode = characteristicTypeCode;
	}

	public String getCharacteristicTypeDescription() {
		return characteristicTypeDescription;
	}

	public void setCharacteristicTypeDescription(String characteristicTypeDescription) {
		this.characteristicTypeDescription = characteristicTypeDescription;
	}

	public ArrayList<CharacteristicsEntity> getCharacteristicsList() {
		return characteristicsList;
	}

	public void setCharacteristicsList(ArrayList<CharacteristicsEntity> characteristicsList) {
		this.characteristicsList = characteristicsList;
	}

	@Override
	public String toString() {
		return "RefCharacteristicTypesEntity{" +
			(characteristicTypeCode != null ? " characteristicTypeCode=" + characteristicTypeCode + "," : "") +
			(characteristicTypeDescription != null ? " characteristicTypeDescription=" + characteristicTypeDescription + "," : "") +
			(characteristicsList != null ? " characteristicsList=" + characteristicsList + "," : "") +
			"}";
	}

}