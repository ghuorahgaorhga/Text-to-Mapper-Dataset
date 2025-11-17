package com.mountainphotos.entity;

import java.io.Serializable;

public class PhotosEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private int cameraLensId;

	private int mountainId;

	private String color;

	private String name;

	private MountainEntity mountainEntity;

	private CameraLensEntity cameraLensEntity;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getCameraLensId() {
		return cameraLensId;
	}

	public void setCameraLensId(int cameraLensId) {
		this.cameraLensId = cameraLensId;
	}

	public int getMountainId() {
		return mountainId;
	}

	public void setMountainId(int mountainId) {
		this.mountainId = mountainId;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public MountainEntity getMountainEntity() {
		return mountainEntity;
	}

	public void setMountainEntity(MountainEntity mountainEntity) {
		this.mountainEntity = mountainEntity;
	}

	public CameraLensEntity getCameraLensEntity() {
		return cameraLensEntity;
	}

	public void setCameraLensEntity(CameraLensEntity cameraLensEntity) {
		this.cameraLensEntity = cameraLensEntity;
	}

	@Override
	public String toString() {
		return "PhotosEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(cameraLensId != 0 ? "cameraLensId=" + cameraLensId + "," : "") +
			(mountainId != 0 ? "mountainId=" + mountainId + "," : "") +
			(color != null ? " color=" + color + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(mountainEntity != null ? " mountainEntity=" + mountainEntity + "," : "") +
			(cameraLensEntity != null ? " cameraLensEntity=" + cameraLensEntity + "," : "") +
			"}";
	}

}