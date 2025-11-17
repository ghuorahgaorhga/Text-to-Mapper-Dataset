package com.architecture.entity;

import java.io.Serializable;

public class MillEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int architectId;

	private int id;

	private String location;

	private String name;

	private String type;

	private int builtYear;

	private String notes;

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

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public int getBuiltYear() {
		return builtYear;
	}

	public void setBuiltYear(int builtYear) {
		this.builtYear = builtYear;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public ArchitectEntity getArchitectEntity() {
		return architectEntity;
	}

	public void setArchitectEntity(ArchitectEntity architectEntity) {
		this.architectEntity = architectEntity;
	}

	@Override
	public String toString() {
		return "MillEntity{" +
			(architectId != 0 ? "architectId=" + architectId + "," : "") +
			(id != 0 ? "id=" + id + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(type != null ? " type=" + type + "," : "") +
			(builtYear != 0 ? "builtYear=" + builtYear + "," : "") +
			(notes != null ? " notes=" + notes + "," : "") +
			(architectEntity != null ? " architectEntity=" + architectEntity + "," : "") +
			"}";
	}

}