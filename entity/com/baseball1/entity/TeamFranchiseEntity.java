package com.baseball1.entity;

import java.io.Serializable;

public class TeamFranchiseEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String franchiseId;

	private String franchiseName;

	private String active;

	private String naAssoc;

	public String getFranchiseId() {
		return franchiseId;
	}

	public void setFranchiseId(String franchiseId) {
		this.franchiseId = franchiseId;
	}

	public String getFranchiseName() {
		return franchiseName;
	}

	public void setFranchiseName(String franchiseName) {
		this.franchiseName = franchiseName;
	}

	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	public String getNaAssoc() {
		return naAssoc;
	}

	public void setNaAssoc(String naAssoc) {
		this.naAssoc = naAssoc;
	}

	@Override
	public String toString() {
		return "TeamFranchiseEntity{" +
			(franchiseId != null ? " franchiseId=" + franchiseId + "," : "") +
			(franchiseName != null ? " franchiseName=" + franchiseName + "," : "") +
			(active != null ? " active=" + active + "," : "") +
			(naAssoc != null ? " naAssoc=" + naAssoc + "," : "") +
			"}";
	}

}