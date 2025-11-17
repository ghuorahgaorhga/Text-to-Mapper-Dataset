package com.entertainmentawards.entity;

import java.io.Serializable;

public class ArtworkEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int artworkId;

	private String type;

	private String name;

	private NominationEntity nominationEntity;

	public int getArtworkId() {
		return artworkId;
	}

	public void setArtworkId(int artworkId) {
		this.artworkId = artworkId;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public NominationEntity getNominationEntity() {
		return nominationEntity;
	}

	public void setNominationEntity(NominationEntity nominationEntity) {
		this.nominationEntity = nominationEntity;
	}

	@Override
	public String toString() {
		return "ArtworkEntity{" +
			(artworkId != 0 ? "artworkId=" + artworkId + "," : "") +
			(type != null ? " type=" + type + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(nominationEntity != null ? " nominationEntity=" + nominationEntity + "," : "") +
			"}";
	}

}