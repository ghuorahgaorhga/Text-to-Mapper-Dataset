package com.partypeople.entity;

import java.io.Serializable;

public class RegionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int regionId;

	private String regionName;

	private String date;

	private String label;

	private String format;

	private String catalogue;

	private PartyEntity partyEntity;

	public int getRegionId() {
		return regionId;
	}

	public void setRegionId(int regionId) {
		this.regionId = regionId;
	}

	public String getRegionName() {
		return regionName;
	}

	public void setRegionName(String regionName) {
		this.regionName = regionName;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public String getFormat() {
		return format;
	}

	public void setFormat(String format) {
		this.format = format;
	}

	public String getCatalogue() {
		return catalogue;
	}

	public void setCatalogue(String catalogue) {
		this.catalogue = catalogue;
	}

	public PartyEntity getPartyEntity() {
		return partyEntity;
	}

	public void setPartyEntity(PartyEntity partyEntity) {
		this.partyEntity = partyEntity;
	}

	@Override
	public String toString() {
		return "RegionEntity{" +
			(regionId != 0 ? "regionId=" + regionId + "," : "") +
			(regionName != null ? " regionName=" + regionName + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(label != null ? " label=" + label + "," : "") +
			(format != null ? " format=" + format + "," : "") +
			(catalogue != null ? " catalogue=" + catalogue + "," : "") +
			(partyEntity != null ? " partyEntity=" + partyEntity + "," : "") +
			"}";
	}

}