package com.trackinggrantsforresearch.entity;

import java.io.Serializable;

public class ProjectStaffEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double staffId;

	private int projectId;

	private String roleCode;

	private String dateFrom;

	private String dateTo;

	private String otherDetails;

	private StaffRolesEntity staffRolesEntity;

	private ProjectsEntity projectsEntity;

	public Double getStaffId() {
		return staffId;
	}

	public void setStaffId(Double staffId) {
		this.staffId = staffId;
	}

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public String getRoleCode() {
		return roleCode;
	}

	public void setRoleCode(String roleCode) {
		this.roleCode = roleCode;
	}

	public String getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(String dateFrom) {
		this.dateFrom = dateFrom;
	}

	public String getDateTo() {
		return dateTo;
	}

	public void setDateTo(String dateTo) {
		this.dateTo = dateTo;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public StaffRolesEntity getStaffRolesEntity() {
		return staffRolesEntity;
	}

	public void setStaffRolesEntity(StaffRolesEntity staffRolesEntity) {
		this.staffRolesEntity = staffRolesEntity;
	}

	public ProjectsEntity getProjectsEntity() {
		return projectsEntity;
	}

	public void setProjectsEntity(ProjectsEntity projectsEntity) {
		this.projectsEntity = projectsEntity;
	}

	@Override
	public String toString() {
		return "ProjectStaffEntity{" +
			(staffId != null ? " staffId=" + staffId + "," : "") +
			(projectId != 0 ? "projectId=" + projectId + "," : "") +
			(roleCode != null ? " roleCode=" + roleCode + "," : "") +
			(dateFrom != null ? " dateFrom=" + dateFrom + "," : "") +
			(dateTo != null ? " dateTo=" + dateTo + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(staffRolesEntity != null ? " staffRolesEntity=" + staffRolesEntity + "," : "") +
			(projectsEntity != null ? " projectsEntity=" + projectsEntity + "," : "") +
			"}";
	}

}