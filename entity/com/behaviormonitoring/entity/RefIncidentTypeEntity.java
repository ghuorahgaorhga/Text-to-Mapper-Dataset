package com.behaviormonitoring.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefIncidentTypeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String incidentTypeCode;

	private String incidentTypeDescription;

	private ArrayList<BehaviorIncidentEntity> behaviorIncidentList;

	public String getIncidentTypeCode() {
		return incidentTypeCode;
	}

	public void setIncidentTypeCode(String incidentTypeCode) {
		this.incidentTypeCode = incidentTypeCode;
	}

	public String getIncidentTypeDescription() {
		return incidentTypeDescription;
	}

	public void setIncidentTypeDescription(String incidentTypeDescription) {
		this.incidentTypeDescription = incidentTypeDescription;
	}

	public ArrayList<BehaviorIncidentEntity> getBehaviorIncidentList() {
		return behaviorIncidentList;
	}

	public void setBehaviorIncidentList(ArrayList<BehaviorIncidentEntity> behaviorIncidentList) {
		this.behaviorIncidentList = behaviorIncidentList;
	}

	@Override
	public String toString() {
		return "RefIncidentTypeEntity{" +
			(incidentTypeCode != null ? " incidentTypeCode=" + incidentTypeCode + "," : "") +
			(incidentTypeDescription != null ? " incidentTypeDescription=" + incidentTypeDescription + "," : "") +
			(behaviorIncidentList != null ? " behaviorIncidentList=" + behaviorIncidentList + "," : "") +
			"}";
	}

}