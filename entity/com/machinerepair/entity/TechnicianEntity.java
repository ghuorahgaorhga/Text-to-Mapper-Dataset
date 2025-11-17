package com.machinerepair.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TechnicianEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double technicianId;

	private String name;

	private String team;

	private Double startingYear;

	private int age;

	private ArrayList<MachineEntity> machineList;

	private ArrayList<RepairEntity> repairList;

	public Double getTechnicianId() {
		return technicianId;
	}

	public void setTechnicianId(Double technicianId) {
		this.technicianId = technicianId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getTeam() {
		return team;
	}

	public void setTeam(String team) {
		this.team = team;
	}

	public Double getStartingYear() {
		return startingYear;
	}

	public void setStartingYear(Double startingYear) {
		this.startingYear = startingYear;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public ArrayList<MachineEntity> getMachineList() {
		return machineList;
	}

	public void setMachineList(ArrayList<MachineEntity> machineList) {
		this.machineList = machineList;
	}

	public ArrayList<RepairEntity> getRepairList() {
		return repairList;
	}

	public void setRepairList(ArrayList<RepairEntity> repairList) {
		this.repairList = repairList;
	}

	@Override
	public String toString() {
		return "TechnicianEntity{" +
			(technicianId != null ? " technicianId=" + technicianId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(team != null ? " team=" + team + "," : "") +
			(startingYear != null ? " startingYear=" + startingYear + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(machineList != null ? " machineList=" + machineList + "," : "") +
			(repairList != null ? " repairList=" + repairList + "," : "") +
			"}";
	}

}