package com.assetsmaintenance.entity;

import java.io.Serializable;

public class EngineerVisitsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int engineerVisitId;

	private int contactStaffId;

	private int engineerId;

	private int faultLogEntryId;

	private String faultStatus;

	private String visitStartDatetime;

	private String visitEndDatetime;

	private String otherVisitDetails;

	private StaffEntity staffEntity;

	private MaintenanceEngineersEntity maintenanceEngineersEntity;

	private FaultLogEntity faultLogEntity;

	public int getEngineerVisitId() {
		return engineerVisitId;
	}

	public void setEngineerVisitId(int engineerVisitId) {
		this.engineerVisitId = engineerVisitId;
	}

	public int getContactStaffId() {
		return contactStaffId;
	}

	public void setContactStaffId(int contactStaffId) {
		this.contactStaffId = contactStaffId;
	}

	public int getEngineerId() {
		return engineerId;
	}

	public void setEngineerId(int engineerId) {
		this.engineerId = engineerId;
	}

	public int getFaultLogEntryId() {
		return faultLogEntryId;
	}

	public void setFaultLogEntryId(int faultLogEntryId) {
		this.faultLogEntryId = faultLogEntryId;
	}

	public String getFaultStatus() {
		return faultStatus;
	}

	public void setFaultStatus(String faultStatus) {
		this.faultStatus = faultStatus;
	}

	public String getVisitStartDatetime() {
		return visitStartDatetime;
	}

	public void setVisitStartDatetime(String visitStartDatetime) {
		this.visitStartDatetime = visitStartDatetime;
	}

	public String getVisitEndDatetime() {
		return visitEndDatetime;
	}

	public void setVisitEndDatetime(String visitEndDatetime) {
		this.visitEndDatetime = visitEndDatetime;
	}

	public String getOtherVisitDetails() {
		return otherVisitDetails;
	}

	public void setOtherVisitDetails(String otherVisitDetails) {
		this.otherVisitDetails = otherVisitDetails;
	}

	public StaffEntity getStaffEntity() {
		return staffEntity;
	}

	public void setStaffEntity(StaffEntity staffEntity) {
		this.staffEntity = staffEntity;
	}

	public MaintenanceEngineersEntity getMaintenanceEngineersEntity() {
		return maintenanceEngineersEntity;
	}

	public void setMaintenanceEngineersEntity(MaintenanceEngineersEntity maintenanceEngineersEntity) {
		this.maintenanceEngineersEntity = maintenanceEngineersEntity;
	}

	public FaultLogEntity getFaultLogEntity() {
		return faultLogEntity;
	}

	public void setFaultLogEntity(FaultLogEntity faultLogEntity) {
		this.faultLogEntity = faultLogEntity;
	}

	@Override
	public String toString() {
		return "EngineerVisitsEntity{" +
			(engineerVisitId != 0 ? "engineerVisitId=" + engineerVisitId + "," : "") +
			(contactStaffId != 0 ? "contactStaffId=" + contactStaffId + "," : "") +
			(engineerId != 0 ? "engineerId=" + engineerId + "," : "") +
			(faultLogEntryId != 0 ? "faultLogEntryId=" + faultLogEntryId + "," : "") +
			(faultStatus != null ? " faultStatus=" + faultStatus + "," : "") +
			(visitStartDatetime != null ? " visitStartDatetime=" + visitStartDatetime + "," : "") +
			(visitEndDatetime != null ? " visitEndDatetime=" + visitEndDatetime + "," : "") +
			(otherVisitDetails != null ? " otherVisitDetails=" + otherVisitDetails + "," : "") +
			(staffEntity != null ? " staffEntity=" + staffEntity + "," : "") +
			(maintenanceEngineersEntity != null ? " maintenanceEngineersEntity=" + maintenanceEngineersEntity + "," : "") +
			(faultLogEntity != null ? " faultLogEntity=" + faultLogEntity + "," : "") +
			"}";
	}

}