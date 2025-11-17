package com.crestudentsinformationsystems.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefAchievementTypeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String achievementTypeCode;

	private String achievementTypeDescription;

	private ArrayList<AchievementsEntity> achievementsList;

	public String getAchievementTypeCode() {
		return achievementTypeCode;
	}

	public void setAchievementTypeCode(String achievementTypeCode) {
		this.achievementTypeCode = achievementTypeCode;
	}

	public String getAchievementTypeDescription() {
		return achievementTypeDescription;
	}

	public void setAchievementTypeDescription(String achievementTypeDescription) {
		this.achievementTypeDescription = achievementTypeDescription;
	}

	public ArrayList<AchievementsEntity> getAchievementsList() {
		return achievementsList;
	}

	public void setAchievementsList(ArrayList<AchievementsEntity> achievementsList) {
		this.achievementsList = achievementsList;
	}

	@Override
	public String toString() {
		return "RefAchievementTypeEntity{" +
			(achievementTypeCode != null ? " achievementTypeCode=" + achievementTypeCode + "," : "") +
			(achievementTypeDescription != null ? " achievementTypeDescription=" + achievementTypeDescription + "," : "") +
			(achievementsList != null ? " achievementsList=" + achievementsList + "," : "") +
			"}";
	}

}