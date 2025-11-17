package com.hr1.entity;

import com.restaurants.entity.LocationEntity;

import java.io.Serializable;

import java.util.ArrayList;

public class DepartmentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double departmentId;

	private String departmentName;

	private Double managerId;

	private Double locationId;

	private ArrayList<EmployeesEntity> employeesList;

	private ArrayList<JobHistoryEntity> jobHistoryList;

	private LocationsEntity locationsEntity;

	public Double getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Double departmentId) {
		this.departmentId = departmentId;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public Double getManagerId() {
		return managerId;
	}

	public void setManagerId(Double managerId) {
		this.managerId = managerId;
	}

	public Double getLocationId() {
		return locationId;
	}

	public void setLocationId(Double locationId) {
		this.locationId = locationId;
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

	public LocationsEntity getLocationsEntity() {
		return locationsEntity;
	}

	public void setLocationsEntity(LocationsEntity locationsEntity) {
		this.locationsEntity = locationsEntity;
	}

	@Override
	public String toString() {
		return "DepartmentsEntity{" +
			(departmentId != null ? " departmentId=" + departmentId + "," : "") +
			(departmentName != null ? " departmentName=" + departmentName + "," : "") +
			(managerId != null ? " managerId=" + managerId + "," : "") +
			(locationId != null ? " locationId=" + locationId + "," : "") +
			(employeesList != null ? " employeesList=" + employeesList + "," : "") +
			(jobHistoryList != null ? " jobHistoryList=" + jobHistoryList + "," : "") +
			(locationsEntity != null ? " locationsEntity=" + locationsEntity : "") +
			"}";
	}

}