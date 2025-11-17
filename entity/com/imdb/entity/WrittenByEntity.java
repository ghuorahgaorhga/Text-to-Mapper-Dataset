package com.imdb.entity;

import java.io.Serializable;

public class WrittenByEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private int msid;

	private int wid;

	private WriterEntity writerEntity;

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

	public int getWid() {
		return wid;
	}

	public void setWid(int wid) {
		this.wid = wid;
	}

	public WriterEntity getWriterEntity() {
		return writerEntity;
	}

	public void setWriterEntity(WriterEntity writerEntity) {
		this.writerEntity = writerEntity;
	}

	public CopyrightEntity getCopyrightEntity() {
		return copyrightEntity;
	}

	public void setCopyrightEntity(CopyrightEntity copyrightEntity) {
		this.copyrightEntity = copyrightEntity;
	}

	@Override
	public String toString() {
		return "WrittenByEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(msid != 0 ? "msid=" + msid + "," : "") +
			(wid != 0 ? "wid=" + wid + "," : "") +
			(writerEntity != null ? " writerEntity=" + writerEntity + "," : "") +
			(copyrightEntity != null ? " copyrightEntity=" + copyrightEntity + "," : "") +
			"}";
	}

}