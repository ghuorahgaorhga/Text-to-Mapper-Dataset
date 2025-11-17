package com.architecture.entity;

import java.io.Serializable;

public class BridgeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int architectId;

	private int id;

	private String name;

	private String location;

	private Double lengthMeters;

	private Double lengthFeet;

	private ArchitectEntity architectEntity;

	public int getArchitectId() {
		return architectId;
	}

	public void setArchitectId(int architectId) {
		this.architectId = architectId;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public Double getLengthMeters() {
		return lengthMeters;
	}

	public void setLengthMeters(Double lengthMeters) {
		this.lengthMeters = lengthMeters;
	}

	public Double getLengthFeet() {
		return lengthFeet;
	}

	public void setLengthFeet(Double lengthFeet) {
		this.lengthFeet = lengthFeet;
	}

	public ArchitectEntity getArchitectEntity() {
		return architectEntity;
	}

	public void setArchitectEntity(ArchitectEntity architectEntity) {
		this.architectEntity = architectEntity;
	}

	@Override
	public String toString() {
		return "BridgeEntity{" +
			(architectId != 0 ? "architectId=" + architectId + "," : "") +
			(id != 0 ? "id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(lengthMeters != null ? " lengthMeters=" + lengthMeters + "," : "") +
			(lengthFeet != null ? " lengthFeet=" + lengthFeet + "," : "") +
			(architectEntity != null ? " architectEntity=" + architectEntity + "," : "") +
			"}";
	}

}