package com.warehouse1.entity;

import java.io.Serializable;

public class BoxesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String code;

	private String contents;

	private Double value;

	private int warehouse;

	private WarehousesEntity warehousesEntity;

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getContents() {
		return contents;
	}

	public void setContents(String contents) {
		this.contents = contents;
	}

	public Double getValue() {
		return value;
	}

	public void setValue(Double value) {
		this.value = value;
	}

	public int getWarehouse() {
		return warehouse;
	}

	public void setWarehouse(int warehouse) {
		this.warehouse = warehouse;
	}

	public WarehousesEntity getWarehousesEntity() {
		return warehousesEntity;
	}

	public void setWarehousesEntity(WarehousesEntity warehousesEntity) {
		this.warehousesEntity = warehousesEntity;
	}

	@Override
	public String toString() {
		return "BoxesEntity{" +
			(code != null ? " code=" + code + "," : "") +
			(contents != null ? " contents=" + contents + "," : "") +
			(value != null ? " value=" + value + "," : "") +
			(warehouse != 0 ? "warehouse=" + warehouse + "," : "") +
			(warehousesEntity != null ? " warehousesEntity=" + warehousesEntity + "," : "") +
			"}";
	}

}