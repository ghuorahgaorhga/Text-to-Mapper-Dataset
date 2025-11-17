package com.geo.entity;

import java.io.Serializable;

public class BorderInfoEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String stateName;

	private String border;

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	public String getBorder() {
		return border;
	}

	public void setBorder(String border) {
		this.border = border;
	}

	@Override
	public String toString() {
		return "BorderInfoEntity{" +
			(stateName != null ? " stateName=" + stateName + "," : "") +
			(border != null ? " border=" + border + "," : "") +
			"}";
	}

}