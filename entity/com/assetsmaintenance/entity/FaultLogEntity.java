package com.assetsmaintenance.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class FaultLogEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int faultLogEntryId;

	private int assetId;

	private int recordedByStaffId;

	private String faultLogEntryDatetime;

	private String faultDescription;

	private String otherFaultDetails;

	private StaffEntity staffEntity;

	private AssetsEntity assetsEntity;

	private ArrayList<EngineerVisitsEntity> engineerVisitsList;

	private ArrayList<FaultLogPartsEntity> faultLogPartsList;

	public int getFaultLogEntryId() {
		return faultLogEntryId;
	}

	public void setFaultLogEntryId(int faultLogEntryId) {
		this.faultLogEntryId = faultLogEntryId;
	}

	public int getAssetId() {
		return assetId;
	}

	public void setAssetId(int assetId) {
		this.assetId = assetId;
	}

	public int getRecordedByStaffId() {
		return recordedByStaffId;
	}

	public void setRecordedByStaffId(int recordedByStaffId) {
		this.recordedByStaffId = recordedByStaffId;
	}

	public String getFaultLogEntryDatetime() {
		return faultLogEntryDatetime;
	}

	public void setFaultLogEntryDatetime(String faultLogEntryDatetime) {
		this.faultLogEntryDatetime = faultLogEntryDatetime;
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

	public StaffEntity getStaffEntity() {
		return staffEntity;
	}

	public void setStaffEntity(StaffEntity staffEntity) {
		this.staffEntity = staffEntity;
	}

	public AssetsEntity getAssetsEntity() {
		return assetsEntity;
	}

	public void setAssetsEntity(AssetsEntity assetsEntity) {
		this.assetsEntity = assetsEntity;
	}

	public ArrayList<EngineerVisitsEntity> getEngineerVisitsList() {
		return engineerVisitsList;
	}

	public void setEngineerVisitsList(ArrayList<EngineerVisitsEntity> engineerVisitsList) {
		this.engineerVisitsList = engineerVisitsList;
	}

	public ArrayList<FaultLogPartsEntity> getFaultLogPartsList() {
		return faultLogPartsList;
	}

	public void setFaultLogPartsList(ArrayList<FaultLogPartsEntity> faultLogPartsList) {
		this.faultLogPartsList = faultLogPartsList;
	}

	@Override
	public String toString() {
		return "FaultLogEntity{" +
			(faultLogEntryId != 0 ? "faultLogEntryId=" + faultLogEntryId + "," : "") +
			(assetId != 0 ? "assetId=" + assetId + "," : "") +
			(recordedByStaffId != 0 ? "recordedByStaffId=" + recordedByStaffId + "," : "") +
			(faultLogEntryDatetime != null ? " faultLogEntryDatetime=" + faultLogEntryDatetime + "," : "") +
			(faultDescription != null ? " faultDescription=" + faultDescription + "," : "") +
			(otherFaultDetails != null ? " otherFaultDetails=" + otherFaultDetails + "," : "") +
			(staffEntity != null ? " staffEntity=" + staffEntity + "," : "") +
			(assetsEntity != null ? " assetsEntity=" + assetsEntity + "," : "") +
			(engineerVisitsList != null ? " engineerVisitsList=" + engineerVisitsList + "," : "") +
			(faultLogPartsList != null ? " faultLogPartsList=" + faultLogPartsList + "," : "") +
			"}";
	}

}