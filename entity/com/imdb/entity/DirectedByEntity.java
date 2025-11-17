package com.imdb.entity;

import java.io.Serializable;

public class DirectedByEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private int msid;

	private int did;

	private DirectorEntity directorEntity;

	private CopyrightEntity copyrightEntity;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getMsid() {
		return msid;
	}

	public void setMsid(int msid) {
		this.msid = msid;
	}

	public int getDid() {
		return did;
	}

	public void setDid(int did) {
		this.did = did;
	}

	public DirectorEntity getDirectorEntity() {
		return directorEntity;
	}

	public void setDirectorEntity(DirectorEntity directorEntity) {
		this.directorEntity = directorEntity;
	}

	public CopyrightEntity getCopyrightEntity() {
		return copyrightEntity;
	}

	public void setCopyrightEntity(CopyrightEntity copyrightEntity) {
		this.copyrightEntity = copyrightEntity;
	}

	@Override
	public String toString() {
		return "DirectedByEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(msid != 0 ? "msid=" + msid + "," : "") +
			(did != 0 ? "did=" + did + "," : "") +
			(directorEntity != null ? " directorEntity=" + directorEntity + "," : "") +
			(copyrightEntity != null ? " copyrightEntity=" + copyrightEntity + "," : "") +
			"}";
	}

}