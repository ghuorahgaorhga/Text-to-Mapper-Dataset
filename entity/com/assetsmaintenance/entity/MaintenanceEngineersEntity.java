package com.assetsmaintenance.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MaintenanceEngineersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int engineerId;

	private int companyId;

	private String firstName;

	private String lastName;

	private String otherDetails;

	private ThirdPartyCompaniesEntity thirdPartyCompaniesEntity;

	private ArrayList<SkillsEntity> skillsList;

	private ArrayList<EngineerVisitsEntity> engineerVisitsList;

	public int getEngineerId() {
		return engineerId;
	}

	public void setEngineerId(int engineerId) {
		this.engineerId = engineerId;
	}

	public int getCompanyId() {
		return companyId;
	}

	public void setCompanyId(int companyId) {
		this.companyId = companyId;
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

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ThirdPartyCompaniesEntity getThirdPartyCompaniesEntity() {
		return thirdPartyCompaniesEntity;
	}

	public void setThirdPartyCompaniesEntity(ThirdPartyCompaniesEntity thirdPartyCompaniesEntity) {
		this.thirdPartyCompaniesEntity = thirdPartyCompaniesEntity;
	}

	public ArrayList<SkillsEntity> getSkillsList() {
		return skillsList;
	}

	public void setSkillsList(ArrayList<SkillsEntity> skillsList) {
		this.skillsList = skillsList;
	}

	public ArrayList<EngineerVisitsEntity> getEngineerVisitsList() {
		return engineerVisitsList;
	}

	public void setEngineerVisitsList(ArrayList<EngineerVisitsEntity> engineerVisitsList) {
		this.engineerVisitsList = engineerVisitsList;
	}

	@Override
	public String toString() {
		return "MaintenanceEngineersEntity{" +
			(engineerId != 0 ? "engineerId=" + engineerId + "," : "") +
			(companyId != 0 ? "companyId=" + companyId + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(thirdPartyCompaniesEntity != null ? " thirdPartyCompaniesEntity=" + thirdPartyCompaniesEntity + "," : "") +
			(skillsList != null ? " skillsList=" + skillsList + "," : "") +
			(engineerVisitsList != null ? " engineerVisitsList=" + engineerVisitsList + "," : "") +
			"}";
	}

}