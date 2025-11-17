package com.hr1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class JobsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String jobId;

	private String jobTitle;

	private Double minSalary;

	private Double maxSalary;

	private ArrayList<EmployeesEntity> employeesList;

	private ArrayList<JobHistoryEntity> jobHistoryList;

	public String getJobId() {
		return jobId;
	}

	public void setJobId(String jobId) {
		this.jobId = jobId;
	}

	public String getJobTitle() {
		return jobTitle;
	}

	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}

	public Double getMinSalary() {
		return minSalary;
	}

	public void setMinSalary(Double minSalary) {
		this.minSalary = minSalary;
	}

	public Double getMaxSalary() {
		return maxSalary;
	}

	public void setMaxSalary(Double maxSalary) {
		this.maxSalary = maxSalary;
	}

	public ArrayList<EmployeesEntity> getEmployeesList() {
		return employeesList;
	}

	public void setEmployeesList(ArrayList<EmployeesEntity> employeesList) {
		this.employeesList = employeesList;
	}

	public ArrayList<JobHistoryEntity> getJobHistoryList() {
		return jobHistoryList;
	}

	public void setJobHistoryList(ArrayList<JobHistoryEntity> jobHistoryList) {
		this.jobHistoryList = jobHistoryList;
	}

	@Override
	public String toString() {
		return "JobsEntity{" +
			(jobId != null ? " jobId=" + jobId + "," : "") +
			(jobTitle != null ? " jobTitle=" + jobTitle + "," : "") +
			(minSalary != null ? " minSalary=" + minSalary + "," : "") +
			(maxSalary != null ? " maxSalary=" + maxSalary + "," : "") +
			(employeesList != null ? " employeesList=" + employeesList + "," : "") +
			(jobHistoryList != null ? " jobHistoryList=" + jobHistoryList + "," : "") +
			"}";
	}

}