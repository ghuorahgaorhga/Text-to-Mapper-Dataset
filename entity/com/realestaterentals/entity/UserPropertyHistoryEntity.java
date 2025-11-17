package com.realestaterentals.entity;

import java.io.Serializable;

public class UserPropertyHistoryEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int userId;

	private int propertyId;

	private String datestamp;

	private PropertiesEntity propertiesEntity;

	private UsersEntity usersEntity;

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getPropertyId() {
		return propertyId;
	}

	public void setPropertyId(int propertyId) {
		this.propertyId = propertyId;
	}

	public String getDatestamp() {
		return datestamp;
	}

	public void setDatestamp(String datestamp) {
		this.datestamp = datestamp;
	}

	public PropertiesEntity getPropertiesEntity() {
		return propertiesEntity;
	}

	public void setPropertiesEntity(PropertiesEntity propertiesEntity) {
		this.propertiesEntity = propertiesEntity;
	}

	public UsersEntity getUsersEntity() {
		return usersEntity;
	}

	public void setUsersEntity(UsersEntity usersEntity) {
		this.usersEntity = usersEntity;
	}

	@Override
	public String toString() {
		return "UserPropertyHistoryEntity{" +
			(userId != 0 ? "userId=" + userId + "," : "") +
			(propertyId != 0 ? "propertyId=" + propertyId + "," : "") +
			(datestamp != null ? " datestamp=" + datestamp + "," : "") +
			(propertiesEntity != null ? " propertiesEntity=" + propertiesEntity + "," : "") +
			(usersEntity != null ? " usersEntity=" + usersEntity + "," : "") +
			"}";
	}

}