package com.epinions1.entity;

import java.io.Serializable;

public class TrustEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int sourceUId;

	private int targetUId;

	private int trust;

	private UseracctEntity useracctEntity;

	public int getSourceUId() {
		return sourceUId;
	}

	public void setSourceUId(int sourceUId) {
		this.sourceUId = sourceUId;
	}

	public int getTargetUId() {
		return targetUId;
	}

	public void setTargetUId(int targetUId) {
		this.targetUId = targetUId;
	}

	public int getTrust() {
		return trust;
	}

	public void setTrust(int trust) {
		this.trust = trust;
	}

	public UseracctEntity getUseracctEntity() {
		return useracctEntity;
	}

	public void setUseracctEntity(UseracctEntity useracctEntity) {
		this.useracctEntity = useracctEntity;
	}

	@Override
	public String toString() {
		return "TrustEntity{" +
			(sourceUId != 0 ? "sourceUId=" + sourceUId + "," : "") +
			(targetUId != 0 ? "targetUId=" + targetUId + "," : "") +
			(trust != 0 ? "trust=" + trust + "," : "") +
			(useracctEntity != null ? " useracctEntity=" + useracctEntity + "," : "") +
			"}";
	}

}