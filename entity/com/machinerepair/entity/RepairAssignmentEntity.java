package com.machinerepair.entity;

import java.io.Serializable;

public class RepairAssignmentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int technicianId;

	private int repairId;

	private int machineId;

	public int getTechnicianId() {
		return technicianId;
	}

	public void setTechnicianId(int technicianId) {
		this.technicianId = technicianId;
	}

	public int getRepairId() {
		return repairId;
	}

	public void setRepairId(int repairId) {
		this.repairId = repairId;
	}

	public int getMachineId() {
		return machineId;
	}

	public void setMachineId(int machineId) {
		this.machineId = machineId;
	}

	@Override
	public String toString() {
		return "RepairAssignmentEntity{" +
			(technicianId != 0 ? "technicianId=" + technicianId + "," : "") +
			(repairId != 0 ? "repairId=" + repairId + "," : "") +
			(machineId != 0 ? "machineId=" + machineId + "," : "") +
			"}";
	}

}