package com.machinerepair.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MachineEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int machineId;

	private int makingYear;

	private String clazz;

	private String team;

	private String machineSeries;

	private Double valuePoints;

	private int qualityRank;

	private ArrayList<RepairEntity> repairList;

	private ArrayList<TechnicianEntity> technicianList;

	public int getMachineId() {
		return machineId;
	}

	public void setMachineId(int machineId) {
		this.machineId = machineId;
	}

	public int getMakingYear() {
		return makingYear;
	}

	public void setMakingYear(int makingYear) {
		this.makingYear = makingYear;
	}

	public String getClazz() {
		return clazz;
	}

	public void setClazz(String clazz) {
		this.clazz = clazz;
	}

	public String getTeam() {
		return team;
	}

	public void setTeam(String team) {
		this.team = team;
	}

	public String getMachineSeries() {
		return machineSeries;
	}

	public void setMachineSeries(String machineSeries) {
		this.machineSeries = machineSeries;
	}

	public Double getValuePoints() {
		return valuePoints;
	}

	public void setValuePoints(Double valuePoints) {
		this.valuePoints = valuePoints;
	}

	public int getQualityRank() {
		return qualityRank;
	}

	public void setQualityRank(int qualityRank) {
		this.qualityRank = qualityRank;
	}

	public ArrayList<RepairEntity> getRepairList() {
		return repairList;
	}

	public void setRepairList(ArrayList<RepairEntity> repairList) {
		this.repairList = repairList;
	}

	public ArrayList<TechnicianEntity> getTechnicianList() {
		return technicianList;
	}

	public void setTechnicianList(ArrayList<TechnicianEntity> technicianList) {
		this.technicianList = technicianList;
	}

	@Override
	public String toString() {
		return "MachineEntity{" +
			(machineId != 0 ? "machineId=" + machineId + "," : "") +
			(makingYear != 0 ? "makingYear=" + makingYear + "," : "") +
			(clazz != null ? " clazz=" + clazz + "," : "") +
			(team != null ? " team=" + team + "," : "") +
			(machineSeries != null ? " machineSeries=" + machineSeries + "," : "") +
			(valuePoints != null ? " valuePoints=" + valuePoints + "," : "") +
			(qualityRank != 0 ? "qualityRank=" + qualityRank + "," : "") +
			(repairList != null ? " repairList=" + repairList + "," : "") +
			(technicianList != null ? " technicianList=" + technicianList + "," : "") +
			"}";
	}

}