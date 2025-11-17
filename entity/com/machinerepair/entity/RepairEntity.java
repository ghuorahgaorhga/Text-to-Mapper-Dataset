package com.machinerepair.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RepairEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int repairId;

	private String name;

	private String launchDate;

	private String notes;

	private ArrayList<MachineEntity> machineList;

	private ArrayList<TechnicianEntity> technicianList;

	public int getRepairId() {
		return repairId;
	}

	public void setRepairId(int repairId) {
		this.repairId = repairId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLaunchDate() {
		return launchDate;
	}

	public void setLaunchDate(String launchDate) {
		this.launchDate = launchDate;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public ArrayList<MachineEntity> getMachineList() {
		return machineList;
	}

	public void setMachineList(ArrayList<MachineEntity> machineList) {
		this.machineList = machineList;
	}

	public ArrayList<TechnicianEntity> getTechnicianList() {
		return technicianList;
	}

	public void setTechnicianList(ArrayList<TechnicianEntity> technicianList) {
		this.technicianList = technicianList;
	}

	@Override
	public String toString() {
		return "RepairEntity{" +
			(repairId != 0 ? "repairId=" + repairId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(launchDate != null ? " launchDate=" + launchDate + "," : "") +
			(notes != null ? " notes=" + notes + "," : "") +
			(machineList != null ? " machineList=" + machineList + "," : "") +
			(technicianList != null ? " technicianList=" + technicianList + "," : "") +
			"}";
	}

}