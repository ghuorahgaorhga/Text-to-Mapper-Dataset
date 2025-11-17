package com.pilot1.entity;

import java.io.Serializable;

public class PilotskillsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String pilotName;

	private String planeName;

	private int age;

	private HangarEntity hangarEntity;

	public String getPilotName() {
		return pilotName;
	}

	public void setPilotName(String pilotName) {
		this.pilotName = pilotName;
	}

	public String getPlaneName() {
		return planeName;
	}

	public void setPlaneName(String planeName) {
		this.planeName = planeName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public HangarEntity getHangarEntity() {
		return hangarEntity;
	}

	public void setHangarEntity(HangarEntity hangarEntity) {
		this.hangarEntity = hangarEntity;
	}

	@Override
	public String toString() {
		return "PilotskillsEntity{" +
			(pilotName != null ? " pilotName=" + pilotName + "," : "") +
			(planeName != null ? " planeName=" + planeName + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(hangarEntity != null ? " hangarEntity=" + hangarEntity + "," : "") +
			"}";
	}

}