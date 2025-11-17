package com.assetsmaintenance.entity;

import java.io.Serializable;

public class SkillsRequiredToFixEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int partFaultId;

	private int skillId;

	public int getPartFaultId() {
		return partFaultId;
	}

	public void setPartFaultId(int partFaultId) {
		this.partFaultId = partFaultId;
	}

	public int getSkillId() {
		return skillId;
	}

	public void setSkillId(int skillId) {
		this.skillId = skillId;
	}

	@Override
	public String toString() {
		return "SkillsRequiredToFixEntity{" +
			(partFaultId != 0 ? "partFaultId=" + partFaultId + "," : "") +
			(skillId != 0 ? "skillId=" + skillId + "," : "") +
			"}";
	}

}