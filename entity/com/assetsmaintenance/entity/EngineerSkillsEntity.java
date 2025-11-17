package com.assetsmaintenance.entity;

import java.io.Serializable;

public class EngineerSkillsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int engineerId;

	private int skillId;

	public int getEngineerId() {
		return engineerId;
	}

	public void setEngineerId(int engineerId) {
		this.engineerId = engineerId;
	}

	public int getSkillId() {
		return skillId;
	}

	public void setSkillId(int skillId) {
		this.skillId = skillId;
	}

	@Override
	public String toString() {
		return "EngineerSkillsEntity{" +
			(engineerId != 0 ? "engineerId=" + engineerId + "," : "") +
			(skillId != 0 ? "skillId=" + skillId + "," : "") +
			"}";
	}

}