package com.scholar.entity;

import java.io.Serializable;

public class DatasetEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int datasetId;

	private String datasetName;

	public int getDatasetId() {
		return datasetId;
	}

	public void setDatasetId(int datasetId) {
		this.datasetId = datasetId;
	}

	public String getDatasetName() {
		return datasetName;
	}

	public void setDatasetName(String datasetName) {
		this.datasetName = datasetName;
	}

	@Override
	public String toString() {
		return "DatasetEntity{" +
			(datasetId != 0 ? "datasetId=" + datasetId + "," : "") +
			(datasetName != null ? " datasetName=" + datasetName + "," : "") +
			"}";
	}

}