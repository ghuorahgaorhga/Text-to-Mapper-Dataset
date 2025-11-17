package com.hospital1.entity;

import java.io.Serializable;

public class OnCallEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int nurse;

	private int blockFloor;

	private int blockCode;

	private String onCallStart;

	private String onCallEnd;

	private BlockEntity blockEntity;

	private NurseEntity nurseEntity;

	public int getNurse() {
		return nurse;
	}

	public void setNurse(int nurse) {
		this.nurse = nurse;
	}

	public int getBlockFloor() {
		return blockFloor;
	}

	public void setBlockFloor(int blockFloor) {
		this.blockFloor = blockFloor;
	}

	public int getBlockCode() {
		return blockCode;
	}

	public void setBlockCode(int blockCode) {
		this.blockCode = blockCode;
	}

	public String getOnCallStart() {
		return onCallStart;
	}

	public void setOnCallStart(String onCallStart) {
		this.onCallStart = onCallStart;
	}

	public String getOnCallEnd() {
		return onCallEnd;
	}

	public void setOnCallEnd(String onCallEnd) {
		this.onCallEnd = onCallEnd;
	}

	public BlockEntity getBlockEntity() {
		return blockEntity;
	}

	public void setBlockEntity(BlockEntity blockEntity) {
		this.blockEntity = blockEntity;
	}

	public NurseEntity getNurseEntity() {
		return nurseEntity;
	}

	public void setNurseEntity(NurseEntity nurseEntity) {
		this.nurseEntity = nurseEntity;
	}

	@Override
	public String toString() {
		return "OnCallEntity{" +
			(nurse != 0 ? "nurse=" + nurse + "," : "") +
			(blockFloor != 0 ? "blockFloor=" + blockFloor + "," : "") +
			(blockCode != 0 ? "blockCode=" + blockCode + "," : "") +
			(onCallStart != null ? " onCallStart=" + onCallStart + "," : "") +
			(onCallEnd != null ? " onCallEnd=" + onCallEnd + "," : "") +
			(blockEntity != null ? " blockEntity=" + blockEntity + "," : "") +
			(nurseEntity != null ? " nurseEntity=" + nurseEntity + "," : "") +
			"}";
	}

}