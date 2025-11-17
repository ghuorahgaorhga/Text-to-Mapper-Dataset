package com.imdb.entity;

import java.io.Serializable;

public class MadeByEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private int msid;

	private int pid;

	private ProducerEntity producerEntity;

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

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public ProducerEntity getProducerEntity() {
		return producerEntity;
	}

	public void setProducerEntity(ProducerEntity producerEntity) {
		this.producerEntity = producerEntity;
	}

	public CopyrightEntity getCopyrightEntity() {
		return copyrightEntity;
	}

	public void setCopyrightEntity(CopyrightEntity copyrightEntity) {
		this.copyrightEntity = copyrightEntity;
	}

	@Override
	public String toString() {
		return "MadeByEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(msid != 0 ? "msid=" + msid + "," : "") +
			(pid != 0 ? "pid=" + pid + "," : "") +
			(producerEntity != null ? " producerEntity=" + producerEntity + "," : "") +
			(copyrightEntity != null ? " copyrightEntity=" + copyrightEntity + "," : "") +
			"}";
	}

}