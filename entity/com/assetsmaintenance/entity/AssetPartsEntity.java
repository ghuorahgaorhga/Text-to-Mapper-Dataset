package com.assetsmaintenance.entity;

import java.io.Serializable;

public class AssetPartsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int assetId;

	private int partId;

	public int getAssetId() {
		return assetId;
	}

	public void setAssetId(int assetId) {
		this.assetId = assetId;
	}

	public int getPartId() {
		return partId;
	}

	public void setPartId(int partId) {
		this.partId = partId;
	}

	@Override
	public String toString() {
		return "AssetPartsEntity{" +
			(assetId != 0 ? "assetId=" + assetId + "," : "") +
			(partId != 0 ? "partId=" + partId + "," : "") +
			"}";
	}

}