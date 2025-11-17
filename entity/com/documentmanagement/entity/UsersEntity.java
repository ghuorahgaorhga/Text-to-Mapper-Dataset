package com.documentmanagement.entity;

import java.io.Serializable;

public class UsersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int userId;

	private String roleCode;

	private String userName;

	private String userLogin;

	private String password;

	private RolesEntity rolesEntity;

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getRoleCode() {
		return roleCode;
	}

	public void setRoleCode(String roleCode) {
		this.roleCode = roleCode;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserLogin() {
		return userLogin;
	}

	public void setUserLogin(String userLogin) {
		this.userLogin = userLogin;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public RolesEntity getRolesEntity() {
		return rolesEntity;
	}

	public void setRolesEntity(RolesEntity rolesEntity) {
		this.rolesEntity = rolesEntity;
	}

	@Override
	public String toString() {
		return "UsersEntity{" +
			(userId != 0 ? "userId=" + userId + "," : "") +
			(roleCode != null ? " roleCode=" + roleCode + "," : "") +
			(userName != null ? " userName=" + userName + "," : "") +
			(userLogin != null ? " userLogin=" + userLogin + "," : "") +
			(password != null ? " password=" + password + "," : "") +
			(rolesEntity != null ? " rolesEntity=" + rolesEntity + "," : "") +
			"}";
	}

}