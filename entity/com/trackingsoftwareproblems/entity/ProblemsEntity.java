package com.trackingsoftwareproblems.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProblemsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int problemId;

	private int productId;

	private int closureAuthorisedByStaffId;

	private int reportedByStaffId;

	private String dateProblemReported;

	private String dateProblemClosed;

	private String problemDescription;

	private String otherProblemDetails;

	private ArrayList<ProblemLogEntity> problemLogList;

	private StaffEntity staffEntity;

	private ProductEntity productEntity;

	public int getProblemId() {
		return problemId;
	}

	public void setProblemId(int problemId) {
		this.problemId = problemId;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getClosureAuthorisedByStaffId() {
		return closureAuthorisedByStaffId;
	}

	public void setClosureAuthorisedByStaffId(int closureAuthorisedByStaffId) {
		this.closureAuthorisedByStaffId = closureAuthorisedByStaffId;
	}

	public int getReportedByStaffId() {
		return reportedByStaffId;
	}

	public void setReportedByStaffId(int reportedByStaffId) {
		this.reportedByStaffId = reportedByStaffId;
	}

	public String getDateProblemReported() {
		return dateProblemReported;
	}

	public void setDateProblemReported(String dateProblemReported) {
		this.dateProblemReported = dateProblemReported;
	}

	public String getDateProblemClosed() {
		return dateProblemClosed;
	}

	public void setDateProblemClosed(String dateProblemClosed) {
		this.dateProblemClosed = dateProblemClosed;
	}

	public String getProblemDescription() {
		return problemDescription;
	}

	public void setProblemDescription(String problemDescription) {
		this.problemDescription = problemDescription;
	}

	public String getOtherProblemDetails() {
		return otherProblemDetails;
	}

	public void setOtherProblemDetails(String otherProblemDetails) {
		this.otherProblemDetails = otherProblemDetails;
	}

	public ArrayList<ProblemLogEntity> getProblemLogList() {
		return problemLogList;
	}

	public void setProblemLogList(ArrayList<ProblemLogEntity> problemLogList) {
		this.problemLogList = problemLogList;
	}

	public StaffEntity getStaffEntity() {
		return staffEntity;
	}

	public void setStaffEntity(StaffEntity staffEntity) {
		this.staffEntity = staffEntity;
	}

	public ProductEntity getProductEntity() {
		return productEntity;
	}

	public void setProductEntity(ProductEntity productEntity) {
		this.productEntity = productEntity;
	}

	@Override
	public String toString() {
		return "ProblemsEntity{" +
			(problemId != 0 ? "problemId=" + problemId + "," : "") +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(closureAuthorisedByStaffId != 0 ? "closureAuthorisedByStaffId=" + closureAuthorisedByStaffId + "," : "") +
			(reportedByStaffId != 0 ? "reportedByStaffId=" + reportedByStaffId + "," : "") +
			(dateProblemReported != null ? " dateProblemReported=" + dateProblemReported + "," : "") +
			(dateProblemClosed != null ? " dateProblemClosed=" + dateProblemClosed + "," : "") +
			(problemDescription != null ? " problemDescription=" + problemDescription + "," : "") +
			(otherProblemDetails != null ? " otherProblemDetails=" + otherProblemDetails + "," : "") +
			(problemLogList != null ? " problemLogList=" + problemLogList + "," : "") +
			(staffEntity != null ? " staffEntity=" + staffEntity + "," : "") +
			(productEntity != null ? " productEntity=" + productEntity + "," : "") +
			"}";
	}

}