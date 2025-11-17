package com.productsgencharacteristics.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CharacteristicsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int characteristicId;

	private String characteristicTypeCode;

	private String characteristicDataType;

	private String characteristicName;

	private String otherCharacteristicDetails;

	private RefCharacteristicTypesEntity refCharacteristicTypesEntity;

	private ArrayList<ProductCharacteristicsEntity> productCharacteristicsList;

	public int getCharacteristicId() {
		return characteristicId;
	}

	public void setCharacteristicId(int characteristicId) {
		this.characteristicId = characteristicId;
	}

	public String getCharacteristicTypeCode() {
		return characteristicTypeCode;
	}

	public void setCharacteristicTypeCode(String characteristicTypeCode) {
		this.characteristicTypeCode = characteristicTypeCode;
	}

	public String getCharacteristicDataType() {
		return characteristicDataType;
	}

	public void setCharacteristicDataType(String characteristicDataType) {
		this.characteristicDataType = characteristicDataType;
	}

	public String getCharacteristicName() {
		return characteristicName;
	}

	public void setCharacteristicName(String characteristicName) {
		this.characteristicName = characteristicName;
	}

	public String getOtherCharacteristicDetails() {
		return otherCharacteristicDetails;
	}

	public void setOtherCharacteristicDetails(String otherCharacteristicDetails) {
		this.otherCharacteristicDetails = otherCharacteristicDetails;
	}

	public RefCharacteristicTypesEntity getRefCharacteristicTypesEntity() {
		return refCharacteristicTypesEntity;
	}

	public void setRefCharacteristicTypesEntity(RefCharacteristicTypesEntity refCharacteristicTypesEntity) {
		this.refCharacteristicTypesEntity = refCharacteristicTypesEntity;
	}

	public ArrayList<ProductCharacteristicsEntity> getProductCharacteristicsList() {
		return productCharacteristicsList;
	}

	public void setProductCharacteristicsList(ArrayList<ProductCharacteristicsEntity> productCharacteristicsList) {
		this.productCharacteristicsList = productCharacteristicsList;
	}

	@Override
	public String toString() {
		return "CharacteristicsEntity{" +
			(characteristicId != 0 ? "characteristicId=" + characteristicId + "," : "") +
			(characteristicTypeCode != null ? " characteristicTypeCode=" + characteristicTypeCode + "," : "") +
			(characteristicDataType != null ? " characteristicDataType=" + characteristicDataType + "," : "") +
			(characteristicName != null ? " characteristicName=" + characteristicName + "," : "") +
			(otherCharacteristicDetails != null ? " otherCharacteristicDetails=" + otherCharacteristicDetails + "," : "") +
			(refCharacteristicTypesEntity != null ? " refCharacteristicTypesEntity=" + refCharacteristicTypesEntity + "," : "") +
			(productCharacteristicsList != null ? " productCharacteristicsList=" + productCharacteristicsList + "," : "") +
			"}";
	}

}