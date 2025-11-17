package com.imdb.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CopyrightEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private int msid;

	private int cid;

	private ArrayList<CastEntity> castList;

	private ArrayList<ClassificationEntity> classificationList;

	private ArrayList<DirectedByEntity> directedByList;

	private ArrayList<MadeByEntity> madeByList;

	private ArrayList<WrittenByEntity> writtenByList;

	private ArrayList<TagsEntity> tagsList;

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

	public int getCid() {
		return cid;
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public ArrayList<CastEntity> getCastList() {
		return castList;
	}

	public void setCastList(ArrayList<CastEntity> castList) {
		this.castList = castList;
	}

	public ArrayList<ClassificationEntity> getClassificationList() {
		return classificationList;
	}

	public void setClassificationList(ArrayList<ClassificationEntity> classificationList) {
		this.classificationList = classificationList;
	}

	public ArrayList<DirectedByEntity> getDirectedByList() {
		return directedByList;
	}

	public void setDirectedByList(ArrayList<DirectedByEntity> directedByList) {
		this.directedByList = directedByList;
	}

	public ArrayList<MadeByEntity> getMadeByList() {
		return madeByList;
	}

	public void setMadeByList(ArrayList<MadeByEntity> madeByList) {
		this.madeByList = madeByList;
	}

	public ArrayList<WrittenByEntity> getWrittenByList() {
		return writtenByList;
	}

	public void setWrittenByList(ArrayList<WrittenByEntity> writtenByList) {
		this.writtenByList = writtenByList;
	}

	public ArrayList<TagsEntity> getTagsList() {
		return tagsList;
	}

	public void setTagsList(ArrayList<TagsEntity> tagsList) {
		this.tagsList = tagsList;
	}

	@Override
	public String toString() {
		return "CopyrightEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(msid != 0 ? "msid=" + msid + "," : "") +
			(cid != 0 ? "cid=" + cid + "," : "") +
			(castList != null ? " castList=" + castList + "," : "") +
			(classificationList != null ? " classificationList=" + classificationList + "," : "") +
			(directedByList != null ? " directedByList=" + directedByList + "," : "") +
			(madeByList != null ? " madeByList=" + madeByList + "," : "") +
			(writtenByList != null ? " writtenByList=" + writtenByList + "," : "") +
			(tagsList != null ? " tagsList=" + tagsList + "," : "") +
			"}";
	}

}