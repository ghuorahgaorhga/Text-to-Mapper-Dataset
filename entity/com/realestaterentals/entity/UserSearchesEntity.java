package com.realestaterentals.entity;

import java.io.Serializable;

public class UserSearchesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int userId;

	private int searchSeq;

	private String searchDatetime;

	private String searchString;

	private UsersEntity usersEntity;

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getSearchSeq() {
		return searchSeq;
	}

	public void setSearchSeq(int searchSeq) {
		this.searchSeq = searchSeq;
	}

	public String getSearchDatetime() {
		return searchDatetime;
	}

	public void setSearchDatetime(String searchDatetime) {
		this.searchDatetime = searchDatetime;
	}

	public String getSearchString() {
		return searchString;
	}

	public void setSearchString(String searchString) {
		this.searchString = searchString;
	}

	public UsersEntity getUsersEntity() {
		return usersEntity;
	}

	public void setUsersEntity(UsersEntity usersEntity) {
		this.usersEntity = usersEntity;
	}

	@Override
	public String toString() {
		return "UserSearchesEntity{" +
			(userId != 0 ? "userId=" + userId + "," : "") +
			(searchSeq != 0 ? "searchSeq=" + searchSeq + "," : "") +
			(searchDatetime != null ? " searchDatetime=" + searchDatetime + "," : "") +
			(searchString != null ? " searchString=" + searchString + "," : "") +
			(usersEntity != null ? " usersEntity=" + usersEntity + "," : "") +
			"}";
	}

}