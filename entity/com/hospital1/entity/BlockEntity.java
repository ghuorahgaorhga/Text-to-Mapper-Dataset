package com.hospital1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BlockEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int blockFloor;

	private int blockCode;

	private ArrayList<RoomEntity> roomList;

	private ArrayList<OnCallEntity> onCallList;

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

	public ArrayList<RoomEntity> getRoomList() {
		return roomList;
	}

	public void setRoomList(ArrayList<RoomEntity> roomList) {
		this.roomList = roomList;
	}

	public ArrayList<OnCallEntity> getOnCallList() {
		return onCallList;
	}

	public void setOnCallList(ArrayList<OnCallEntity> onCallList) {
		this.onCallList = onCallList;
	}

	@Override
	public String toString() {
		return "BlockEntity{" +
			(blockFloor != 0 ? "blockFloor=" + blockFloor + "," : "") +
			(blockCode != 0 ? "blockCode=" + blockCode + "," : "") +
			(roomList != null ? " roomList=" + roomList + "," : "") +
			(onCallList != null ? " onCallList=" + onCallList + "," : "") +
			"}";
	}

}