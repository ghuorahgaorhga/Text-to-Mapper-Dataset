package com.bodybuilder.entity;

import java.io.Serializable;

public class BodyBuilderEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int bodyBuilderId;

	private int peopleId;

	private Double snatch;

	private Double cleanJerk;

	private Double total;

	private PeopleEntity peopleEntity;

	public int getBodyBuilderId() {
		return bodyBuilderId;
	}

	public void setBodyBuilderId(int bodyBuilderId) {
		this.bodyBuilderId = bodyBuilderId;
	}

	public int getPeopleId() {
		return peopleId;
	}

	public void setPeopleId(int peopleId) {
		this.peopleId = peopleId;
	}

	public Double getSnatch() {
		return snatch;
	}

	public void setSnatch(Double snatch) {
		this.snatch = snatch;
	}

	public Double getCleanJerk() {
		return cleanJerk;
	}

	public void setCleanJerk(Double cleanJerk) {
		this.cleanJerk = cleanJerk;
	}

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	public PeopleEntity getPeopleEntity() {
		return peopleEntity;
	}

	public void setPeopleEntity(PeopleEntity peopleEntity) {
		this.peopleEntity = peopleEntity;
	}

	@Override
	public String toString() {
		return "BodyBuilderEntity{" +
			(bodyBuilderId != 0 ? "bodyBuilderId=" + bodyBuilderId + "," : "") +
			(peopleId != 0 ? "peopleId=" + peopleId + "," : "") +
			(snatch != null ? " snatch=" + snatch + "," : "") +
			(cleanJerk != null ? " cleanJerk=" + cleanJerk + "," : "") +
			(total != null ? " total=" + total + "," : "") +
			(peopleEntity != null ? " peopleEntity=" + peopleEntity + "," : "") +
			"}";
	}

}