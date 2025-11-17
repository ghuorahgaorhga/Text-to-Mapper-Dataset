package com.railway.entity;

import java.io.Serializable;

public class RailwayManageEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int railwayId;

	private int managerId;

	private String fromYear;

	private RailwayEntity railwayEntity;

	private ManagerEntity managerEntity;

	public int getRailwayId() {
		return railwayId;
	}

	public void setRailwayId(int railwayId) {
		this.railwayId = railwayId;
	}

	public int getManagerId() {
		return managerId;
	}

	public void setManagerId(int managerId) {
		this.managerId = managerId;
	}

	public String getFromYear() {
		return fromYear;
	}

	public void setFromYear(String fromYear) {
		this.fromYear = fromYear;
	}

	public RailwayEntity getRailwayEntity() {
		return railwayEntity;
	}

	public void setRailwayEntity(RailwayEntity railwayEntity) {
		this.railwayEntity = railwayEntity;
	}

	public ManagerEntity getManagerEntity() {
		return managerEntity;
	}

	public void setManagerEntity(ManagerEntity managerEntity) {
		this.managerEntity = managerEntity;
	}

	@Override
	public String toString() {
		return "RailwayManageEntity{" +
			(railwayId != 0 ? "railwayId=" + railwayId + "," : "") +
			(managerId != 0 ? "managerId=" + managerId + "," : "") +
			(fromYear != null ? " fromYear=" + fromYear + "," : "") +
			(railwayEntity != null ? " railwayEntity=" + railwayEntity + "," : "") +
			(managerEntity != null ? " managerEntity=" + managerEntity + "," : "") +
			"}";
	}

}