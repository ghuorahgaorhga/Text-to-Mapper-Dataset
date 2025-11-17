package com.scholar.entity;

import java.io.Serializable;

public class PaperdatasetEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int paperId;

	private int datasetId;

	public int getPaperId() {
		return paperId;
	}

	public void setPaperId(int paperId) {
		this.paperId = paperId;
	}

	public int getDatasetId() {
		return datasetId;
	}

	public void setDatasetId(int datasetId) {
		this.datasetId = datasetId;
	}

	@Override
	public String toString() {
		return "PaperdatasetEntity{" +
			(paperId != 0 ? "paperId=" + paperId + "," : "") +
			(datasetId != 0 ? "datasetId=" + datasetId + "," : "") +
			"}";
	}

}