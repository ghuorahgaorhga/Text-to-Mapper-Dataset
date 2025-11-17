package com.imdb.entity;

import java.io.Serializable;

public class CastEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private int msid;

	private int aid;

	private int role;

	private CopyrightEntity copyrightEntity;

	private ActorEntity actorEntity;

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

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
	}

	public int getRole() {
		return role;
	}

	public void setRole(int role) {
		this.role = role;
	}

	public CopyrightEntity getCopyrightEntity() {
		return copyrightEntity;
	}

	public void setCopyrightEntity(CopyrightEntity copyrightEntity) {
		this.copyrightEntity = copyrightEntity;
	}

	public ActorEntity getActorEntity() {
		return actorEntity;
	}

	public void setActorEntity(ActorEntity actorEntity) {
		this.actorEntity = actorEntity;
	}

	@Override
	public String toString() {
		return "CastEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(msid != 0 ? "msid=" + msid + "," : "") +
			(aid != 0 ? "aid=" + aid + "," : "") +
			(role != 0 ? "role=" + role + "," : "") +
			(copyrightEntity != null ? " copyrightEntity=" + copyrightEntity + "," : "") +
			(actorEntity != null ? " actorEntity=" + actorEntity + "," : "") +
			"}";
	}

}