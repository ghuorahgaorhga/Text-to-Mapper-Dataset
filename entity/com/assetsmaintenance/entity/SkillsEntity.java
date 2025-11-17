package com.assetsmaintenance.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class SkillsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int skillId;

	private String skillCode;

	private String skillDescription;

	private ArrayList<MaintenanceEngineersEntity> maintenanceEngineersList;

	private ArrayList<PartFaultsEntity> partFaultsList;

	public int getSkillId() {
		return skillId;
	}

	public void setSkillId(int skillId) {
		this.skillId = skillId;
	}

	public String getSkillCode() {
		return skillCode;
	}

	public void setSkillCode(String skillCode) {
		this.skillCode = skillCode;
	}

	public String getSkillDescription() {
		return skillDescription;
	}

	public void setSkillDescription(String skillDescription) {
		this.skillDescription = skillDescription;
	}

	public ArrayList<MaintenanceEngineersEntity> getMaintenanceEngineersList() {
		return maintenanceEngineersList;
	}

	public void setMaintenanceEngineersList(ArrayList<MaintenanceEngineersEntity> maintenanceEngineersList) {
		this.maintenanceEngineersList = maintenanceEngineersList;
	}

	public ArrayList<PartFaultsEntity> getPartFaultsList() {
		return partFaultsList;
	}

	public void setPartFaultsList(ArrayList<PartFaultsEntity> partFaultsList) {
		this.partFaultsList = partFaultsList;
	}

	@Override
	public String toString() {
		return "SkillsEntity{" +
			(skillId != 0 ? "skillId=" + skillId + "," : "") +
			(skillCode != null ? " skillCode=" + skillCode + "," : "") +
			(skillDescription != null ? " skillDescription=" + skillDescription + "," : "") +
			(maintenanceEngineersList != null ? " maintenanceEngineersList=" + maintenanceEngineersList + "," : "") +
			(partFaultsList != null ? " partFaultsList=" + partFaultsList + "," : "") +
			"}";
	}

}