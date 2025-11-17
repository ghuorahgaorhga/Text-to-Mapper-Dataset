package com.hr1.entity;

import java.io.Serializable;

public class JobHistoryEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double employeeId;

	private String startDate;

	private String endDate;

	private String jobId;

	private Double departmentId;

	private JobsEntity jobsEntity;

	private DepartmentsEntity departmentsEntity;

	private EmployeesEntity employeesEntity;

	public Double getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Double employeeId) {
		this.employeeId = employeeId;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getJobId() {
		return jobId;
	}

	public void setJobId(String jobId) {
		this.jobId = jobId;
	}

	public Double getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Double departmentId) {
		this.departmentId = departmentId;
	}

	public JobsEntity getJobsEntity() {
		return jobsEntity;
	}

	public void setJobsEntity(JobsEntity jobsEntity) {
		this.jobsEntity = jobsEntity;
	}

	public DepartmentsEntity getDepartmentsEntity() {
		return departmentsEntity;
	}

	public void setDepartmentsEntity(DepartmentsEntity departmentsEntity) {
		this.departmentsEntity = departmentsEntity;
	}

	public EmployeesEntity getEmployeesEntity() {
		return employeesEntity;
	}

	public void setEmployeesEntity(EmployeesEntity employeesEntity) {
		this.employeesEntity = employeesEntity;
	}

	@Override
	public String toString() {
		return "JobHistoryEntity{" +
			(employeeId != null ? " employeeId=" + employeeId + "," : "") +
			(startDate != null ? " startDate=" + startDate + "," : "") +
			(endDate != null ? " endDate=" + endDate + "," : "") +
			(jobId != null ? " jobId=" + jobId + "," : "") +
			(departmentId != null ? " departmentId=" + departmentId + "," : "") +
			(jobsEntity != null ? " jobsEntity=" + jobsEntity + "," : "") +
			(departmentsEntity != null ? " departmentsEntity=" + departmentsEntity + "," : "") +
			(employeesEntity != null ? " employeesEntity=" + employeesEntity + "," : "") +
			"}";
	}

}