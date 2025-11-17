package com.hospital1.entity;

import java.io.Serializable;

public class RoomEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int roomNumber;

	private String roomType;

	private int blockFloor;

	private int blockCode;

	private boolean unavailable;

	private BlockEntity blockEntity;

	private StayEntity stayEntity;

	public int getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(int roomNumber) {
		this.roomNumber = roomNumber;
	}

	public String getRoomType() {
		return roomType;
	}

	public void setRoomType(String roomType) {
		this.roomType = roomType;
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

	public boolean getUnavailable() {
		return unavailable;
	}

	public void setUnavailable(boolean unavailable) {
		this.unavailable = unavailable;
	}

	public BlockEntity getBlockEntity() {
		return blockEntity;
	}

	public void setBlockEntity(BlockEntity blockEntity) {
		this.blockEntity = blockEntity;
	}

	public StayEntity getStayEntity() {
		return stayEntity;
	}

	public void setStayEntity(StayEntity stayEntity) {
		this.stayEntity = stayEntity;
	}

	@Override
	public String toString() {
		return "RoomEntity{" +
			(roomNumber != 0 ? "roomNumber=" + roomNumber + "," : "") +
			(roomType != null ? " roomType=" + roomType + "," : "") +
			(blockFloor != 0 ? "blockFloor=" + blockFloor + "," : "") +
			(blockCode != 0 ? "blockCode=" + blockCode + "," : "") +
			(unavailable != false ? "unavailable=" + unavailable + "," : "") +
			(blockEntity != null ? " blockEntity=" + blockEntity + "," : "") +
			(stayEntity != null ? " stayEntity=" + stayEntity + "," : "") +
			"}";
	}

}