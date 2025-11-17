package com.documentmanagement.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RolesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String roleCode;

	private String roleDescription;

	private ArrayList<UsersEntity> usersList;

	public String getRoleCode() {
		return roleCode;
	}

	public void setRoleCode(String roleCode) {
		this.roleCode = roleCode;
	}

	public String getRoleDescription() {
		return roleDescription;
	}

	public void setRoleDescription(String roleDescription) {
		this.roleDescription = roleDescription;
	}

	public ArrayList<UsersEntity> getUsersList() {
		return usersList;
	}

	public void setUsersList(ArrayList<UsersEntity> usersList) {
		this.usersList = usersList;
	}

	@Override
	public String toString() {
		return "RolesEntity{" +
			(roleCode != null ? " roleCode=" + roleCode + "," : "") +
			(roleDescription != null ? " roleDescription=" + roleDescription + "," : "") +
			(usersList != null ? " usersList=" + usersList + "," : "") +
			"}";
	}

}