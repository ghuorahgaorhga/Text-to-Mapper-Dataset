package com.geo.entity;

import java.io.Serializable;

public class HighlowEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String stateName;

	private String highestElevation;

	private String lowestPoint;

	private String highestPoint;

	private String lowestElevation;

	private StateEntity stateEntity;

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	public String getHighestElevation() {
		return highestElevation;
	}

	public void setHighestElevation(String highestElevation) {
		this.highestElevation = highestElevation;
	}

	public String getLowestPoint() {
		return lowestPoint;
	}

	public void setLowestPoint(String lowestPoint) {
		this.lowestPoint = lowestPoint;
	}

	public String getHighestPoint() {
		return highestPoint;
	}

	public void setHighestPoint(String highestPoint) {
		this.highestPoint = highestPoint;
	}

	public String getLowestElevation() {
		return lowestElevation;
	}

	public void setLowestElevation(String lowestElevation) {
		this.lowestElevation = lowestElevation;
	}

	public StateEntity getStateEntity() {
		return stateEntity;
	}

	public void setStateEntity(StateEntity stateEntity) {
		this.stateEntity = stateEntity;
	}

	@Override
	public String toString() {
		return "HighlowEntity{" +
			(stateName != null ? " stateName=" + stateName + "," : "") +
			(highestElevation != null ? " highestElevation=" + highestElevation + "," : "") +
			(lowestPoint != null ? " lowestPoint=" + lowestPoint + "," : "") +
			(highestPoint != null ? " highestPoint=" + highestPoint + "," : "") +
			(lowestElevation != null ? " lowestElevation=" + lowestElevation + "," : "") +
			(stateEntity != null ? " stateEntity=" + stateEntity + "," : "") +
			"}";
	}

}