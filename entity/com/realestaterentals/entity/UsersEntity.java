package com.realestaterentals.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class UsersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int userId;

	private String ageCategoryCode;

	private String userCategoryCode;

	private int userAddressId;

	private String isBuyer;

	private String isSeller;

	private String loginName;

	private String password;

	private String dateRegistered;

	private String firstName;

	private String middleName;

	private String lastName;

	private String otherUserDetails;

	private ArrayList<PropertiesEntity> propertiesList;

	private ArrayList<UserPropertyHistoryEntity> userPropertyHistoryList;

	private ArrayList<UserSearchesEntity> userSearchesList;

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getAgeCategoryCode() {
		return ageCategoryCode;
	}

	public void setAgeCategoryCode(String ageCategoryCode) {
		this.ageCategoryCode = ageCategoryCode;
	}

	public String getUserCategoryCode() {
		return userCategoryCode;
	}

	public void setUserCategoryCode(String userCategoryCode) {
		this.userCategoryCode = userCategoryCode;
	}

	public int getUserAddressId() {
		return userAddressId;
	}

	public void setUserAddressId(int userAddressId) {
		this.userAddressId = userAddressId;
	}

	public String getIsBuyer() {
		return isBuyer;
	}

	public void setIsBuyer(String isBuyer) {
		this.isBuyer = isBuyer;
	}

	public String getIsSeller() {
		return isSeller;
	}

	public void setIsSeller(String isSeller) {
		this.isSeller = isSeller;
	}

	public String getLoginName() {
		return loginName;
	}

	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getDateRegistered() {
		return dateRegistered;
	}

	public void setDateRegistered(String dateRegistered) {
		this.dateRegistered = dateRegistered;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getOtherUserDetails() {
		return otherUserDetails;
	}

	public void setOtherUserDetails(String otherUserDetails) {
		this.otherUserDetails = otherUserDetails;
	}

	public ArrayList<PropertiesEntity> getPropertiesList() {
		return propertiesList;
	}

	public void setPropertiesList(ArrayList<PropertiesEntity> propertiesList) {
		this.propertiesList = propertiesList;
	}

	public ArrayList<UserPropertyHistoryEntity> getUserPropertyHistoryList() {
		return userPropertyHistoryList;
	}

	public void setUserPropertyHistoryList(ArrayList<UserPropertyHistoryEntity> userPropertyHistoryList) {
		this.userPropertyHistoryList = userPropertyHistoryList;
	}

	public ArrayList<UserSearchesEntity> getUserSearchesList() {
		return userSearchesList;
	}

	public void setUserSearchesList(ArrayList<UserSearchesEntity> userSearchesList) {
		this.userSearchesList = userSearchesList;
	}

	@Override
	public String toString() {
		return "UsersEntity{" +
			(userId != 0 ? "userId=" + userId + "," : "") +
			(ageCategoryCode != null ? " ageCategoryCode=" + ageCategoryCode + "," : "") +
			(userCategoryCode != null ? " userCategoryCode=" + userCategoryCode + "," : "") +
			(userAddressId != 0 ? "userAddressId=" + userAddressId + "," : "") +
			(isBuyer != null ? " isBuyer=" + isBuyer + "," : "") +
			(isSeller != null ? " isSeller=" + isSeller + "," : "") +
			(loginName != null ? " loginName=" + loginName + "," : "") +
			(password != null ? " password=" + password + "," : "") +
			(dateRegistered != null ? " dateRegistered=" + dateRegistered + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(middleName != null ? " middleName=" + middleName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(otherUserDetails != null ? " otherUserDetails=" + otherUserDetails + "," : "") +
			(propertiesList != null ? " propertiesList=" + propertiesList + "," : "") +
			(userPropertyHistoryList != null ? " userPropertyHistoryList=" + userPropertyHistoryList + "," : "") +
			(userSearchesList != null ? " userSearchesList=" + userSearchesList + "," : "") +
			"}";
	}

}