package com.hr1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class EmployeesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double employeeId;

	private String firstName;

	private String lastName;

	private String email;

	private String phoneNumber;

	private String hireDate;

	private String jobId;

	private Double salary;

	private Double commissionPct;

	private Double managerId;

	private Double departmentId;

	private JobsEntity jobsEntity;

	private DepartmentsEntity departmentsEntity;

	private ArrayList<JobHistoryEntity> jobHistoryList;

	public Double getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Double employeeId) {
		this.employeeId = employeeId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getHireDate() {
		return hireDate;
	}

	public void setHireDate(String hireDate) {
		this.hireDate = hireDate;
	}

	public String getJobId() {
		return jobId;
	}

	public void setJobId(String jobId) {
		this.jobId = jobId;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

	public Double getCommissionPct() {
		return commissionPct;
	}

	public void setCommissionPct(Double commissionPct) {
		this.commissionPct = commissionPct;
	}

	public Double getManagerId() {
		return managerId;
	}

	public void setManagerId(Double managerId) {
		this.managerId = managerId;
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

	public ArrayList<JobHistoryEntity> getJobHistoryList() {
		return jobHistoryList;
	}

	public void setJobHistoryList(ArrayList<JobHistoryEntity> jobHistoryList) {
		this.jobHistoryList = jobHistoryList;
	}

	@Override
	public String toString() {
		return "EmployeesEntity{" +
			(employeeId != null ? " employeeId=" + employeeId + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(email != null ? " email=" + email + "," : "") +
			(phoneNumber != null ? " phoneNumber=" + phoneNumber + "," : "") +
			(hireDate != null ? " hireDate=" + hireDate + "," : "") +
			(jobId != null ? " jobId=" + jobId + "," : "") +
			(salary != null ? " salary=" + salary + "," : "") +
			(commissionPct != null ? " commissionPct=" + commissionPct + "," : "") +
			(managerId != null ? " managerId=" + managerId + "," : "") +
			(departmentId != null ? " departmentId=" + departmentId + "," : "") +
			(jobsEntity != null ? " jobsEntity=" + jobsEntity + "," : "") +
			(departmentsEntity != null ? " departmentsEntity=" + departmentsEntity + "," : "") +
			(jobHistoryList != null ? " jobHistoryList=" + jobHistoryList + "," : "") +
			"}";
	}

}