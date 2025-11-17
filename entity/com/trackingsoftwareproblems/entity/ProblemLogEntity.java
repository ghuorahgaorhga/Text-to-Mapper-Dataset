package com.trackingsoftwareproblems.entity;

import java.io.Serializable;

public class ProblemLogEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int problemLogId;

	private int assignedToStaffId;

	private int problemId;

	private String problemCategoryCode;

	private String problemStatusCode;

	private String logEntryDate;

	private String logEntryDescription;

	private String logEntryFix;

	private String otherLogDetails;

	private ProblemStatusCodesEntity problemStatusCodesEntity;

	private ProblemsEntity problemsEntity;

	private StaffEntity staffEntity;

	private ProblemCategoryCodesEntity problemCategoryCodesEntity;

	public int getProblemLogId() {
		return problemLogId;
	}

	public void setProblemLogId(int problemLogId) {
		this.problemLogId = problemLogId;
	}

	public int getAssignedToStaffId() {
		return assignedToStaffId;
	}

	public void setAssignedToStaffId(int assignedToStaffId) {
		this.assignedToStaffId = assignedToStaffId;
	}

	public int getProblemId() {
		return problemId;
	}

	public void setProblemId(int problemId) {
		this.problemId = problemId;
	}

	public String getProblemCategoryCode() {
		return problemCategoryCode;
	}

	public void setProblemCategoryCode(String problemCategoryCode) {
		this.problemCategoryCode = problemCategoryCode;
	}

	public String getProblemStatusCode() {
		return problemStatusCode;
	}

	public void setProblemStatusCode(String problemStatusCode) {
		this.problemStatusCode = problemStatusCode;
	}

	public String getLogEntryDate() {
		return logEntryDate;
	}

	public void setLogEntryDate(String logEntryDate) {
		this.logEntryDate = logEntryDate;
	}

	public String getLogEntryDescription() {
		return logEntryDescription;
	}

	public void setLogEntryDescription(String logEntryDescription) {
		this.logEntryDescription = logEntryDescription;
	}

	public String getLogEntryFix() {
		return logEntryFix;
	}

	public void setLogEntryFix(String logEntryFix) {
		this.logEntryFix = logEntryFix;
	}

	public String getOtherLogDetails() {
		return otherLogDetails;
	}

	public void setOtherLogDetails(String otherLogDetails) {
		this.otherLogDetails = otherLogDetails;
	}

	public ProblemStatusCodesEntity getProblemStatusCodesEntity() {
		return problemStatusCodesEntity;
	}

	public void setProblemStatusCodesEntity(ProblemStatusCodesEntity problemStatusCodesEntity) {
		this.problemStatusCodesEntity = problemStatusCodesEntity;
	}

	public ProblemsEntity getProblemsEntity() {
		return problemsEntity;
	}

	public void setProblemsEntity(ProblemsEntity problemsEntity) {
		this.problemsEntity = problemsEntity;
	}

	public StaffEntity getStaffEntity() {
		return staffEntity;
	}

	public void setStaffEntity(StaffEntity staffEntity) {
		this.staffEntity = staffEntity;
	}

	public ProblemCategoryCodesEntity getProblemCategoryCodesEntity() {
		return problemCategoryCodesEntity;
	}

	public void setProblemCategoryCodesEntity(ProblemCategoryCodesEntity problemCategoryCodesEntity) {
		this.problemCategoryCodesEntity = problemCategoryCodesEntity;
	}

	@Override
	public String toString() {
		return "ProblemLogEntity{" +
			(problemLogId != 0 ? "problemLogId=" + problemLogId + "," : "") +
			(assignedToStaffId != 0 ? "assignedToStaffId=" + assignedToStaffId + "," : "") +
			(problemId != 0 ? "problemId=" + problemId + "," : "") +
			(problemCategoryCode != null ? " problemCategoryCode=" + problemCategoryCode + "," : "") +
			(problemStatusCode != null ? " problemStatusCode=" + problemStatusCode + "," : "") +
			(logEntryDate != null ? " logEntryDate=" + logEntryDate + "," : "") +
			(logEntryDescription != null ? " logEntryDescription=" + logEntryDescription + "," : "") +
			(logEntryFix != null ? " logEntryFix=" + logEntryFix + "," : "") +
			(otherLogDetails != null ? " otherLogDetails=" + otherLogDetails + "," : "") +
			(problemStatusCodesEntity != null ? " problemStatusCodesEntity=" + problemStatusCodesEntity + "," : "") +
			(problemsEntity != null ? " problemsEntity=" + problemsEntity + "," : "") +
			(staffEntity != null ? " staffEntity=" + staffEntity + "," : "") +
			(problemCategoryCodesEntity != null ? " problemCategoryCodesEntity=" + problemCategoryCodesEntity + "," : "") +
			"}";
	}

}