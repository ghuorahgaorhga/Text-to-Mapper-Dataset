package com.assetsmaintenance.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PartFaultsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int partFaultId;

	private int partId;

	private String faultShortName;

	private String faultDescription;

	private String otherFaultDetails;

	private PartsEntity partsEntity;

	private ArrayList<FaultLogPartsEntity> faultLogPartsList;

	private ArrayList<SkillsEntity> skillsList;

	public int getPartFaultId() {
		return partFaultId;
	}

	public void setPartFaultId(int partFaultId) {
		this.partFaultId = partFaultId;
	}

	public int getPartId() {
		return partId;
	}

	public void setPartId(int partId) {
		this.partId = partId;
	}

	public String getFaultShortName() {
		return faultShortName;
	}

	public void setFaultShortName(String faultShortName) {
		this.faultShortName = faultShortName;
	}

	public String getFaultDescription() {
		return faultDescription;
	}

	public void setFaultDescription(String faultDescription) {
		this.faultDescription = faultDescription;
	}

	public String getOtherFaultDetails() {
		return otherFaultDetails;
	}

	public void setOtherFaultDetails(String otherFaultDetails) {
		this.otherFaultDetails = otherFaultDetails;
	}

	public PartsEntity getPartsEntity() {
		return partsEntity;
	}

	public void setPartsEntity(PartsEntity partsEntity) {
		this.partsEntity = partsEntity;
	}

	public ArrayList<FaultLogPartsEntity> getFaultLogPartsList() {
		return faultLogPartsList;
	}

	public void setFaultLogPartsList(ArrayList<FaultLogPartsEntity> faultLogPartsList) {
		this.faultLogPartsList = faultLogPartsList;
	}

	public ArrayList<SkillsEntity> getSkillsList() {
		return skillsList;
	}

	public void setSkillsList(ArrayList<SkillsEntity> skillsList) {
		this.skillsList = skillsList;
	}

	@Override
	public String toString() {
		return "PartFaultsEntity{" +
			(partFaultId != 0 ? "partFaultId=" + partFaultId + "," : "") +
			(partId != 0 ? "partId=" + partId + "," : "") +
			(faultShortName != null ? " faultShortName=" + faultShortName + "," : "") +
			(faultDescription != null ? " faultDescription=" + faultDescription + "," : "") +
			(otherFaultDetails != null ? " otherFaultDetails=" + otherFaultDetails + "," : "") +
			(partsEntity != null ? " partsEntity=" + partsEntity + "," : "") +
			(faultLogPartsList != null ? " faultLogPartsList=" + faultLogPartsList + "," : "") +
			(skillsList != null ? " skillsList=" + skillsList + "," : "") +
			"}";
	}

}