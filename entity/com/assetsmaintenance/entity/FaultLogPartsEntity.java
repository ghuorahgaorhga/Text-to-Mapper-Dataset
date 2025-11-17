package com.assetsmaintenance.entity;

import java.io.Serializable;

public class FaultLogPartsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int faultLogEntryId;

	private int partFaultId;

	private String faultStatus;

	private FaultLogEntity faultLogEntity;

	private PartFaultsEntity partFaultsEntity;

	public int getFaultLogEntryId() {
		return faultLogEntryId;
	}

	public void setFaultLogEntryId(int faultLogEntryId) {
		this.faultLogEntryId = faultLogEntryId;
	}

	public int getPartFaultId() {
		return partFaultId;
	}

	public void setPartFaultId(int partFaultId) {
		this.partFaultId = partFaultId;
	}

	public String getFaultStatus() {
		return faultStatus;
	}

	public void setFaultStatus(String faultStatus) {
		this.faultStatus = faultStatus;
	}

	public FaultLogEntity getFaultLogEntity() {
		return faultLogEntity;
	}

	public void setFaultLogEntity(FaultLogEntity faultLogEntity) {
		this.faultLogEntity = faultLogEntity;
	}

	public PartFaultsEntity getPartFaultsEntity() {
		return partFaultsEntity;
	}

	public void setPartFaultsEntity(PartFaultsEntity partFaultsEntity) {
		this.partFaultsEntity = partFaultsEntity;
	}

	@Override
	public String toString() {
		return "FaultLogPartsEntity{" +
			(faultLogEntryId != 0 ? "faultLogEntryId=" + faultLogEntryId + "," : "") +
			(partFaultId != 0 ? "partFaultId=" + partFaultId + "," : "") +
			(faultStatus != null ? " faultStatus=" + faultStatus + "," : "") +
			(faultLogEntity != null ? " faultLogEntity=" + faultLogEntity + "," : "") +
			(partFaultsEntity != null ? " partFaultsEntity=" + partFaultsEntity + "," : "") +
			"}";
	}

}