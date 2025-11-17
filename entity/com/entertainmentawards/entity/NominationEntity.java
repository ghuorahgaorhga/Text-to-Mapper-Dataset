package com.entertainmentawards.entity;

import java.io.Serializable;

public class NominationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int artworkId;

	private int festivalId;

	private String result;

	private FestivalDetailEntity festivalDetailEntity;

	private ArtworkEntity artworkEntity;

	public int getArtworkId() {
		return artworkId;
	}

	public void setArtworkId(int artworkId) {
		this.artworkId = artworkId;
	}

	public int getFestivalId() {
		return festivalId;
	}

	public void setFestivalId(int festivalId) {
		this.festivalId = festivalId;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public FestivalDetailEntity getFestivalDetailEntity() {
		return festivalDetailEntity;
	}

	public void setFestivalDetailEntity(FestivalDetailEntity festivalDetailEntity) {
		this.festivalDetailEntity = festivalDetailEntity;
	}

	public ArtworkEntity getArtworkEntity() {
		return artworkEntity;
	}

	public void setArtworkEntity(ArtworkEntity artworkEntity) {
		this.artworkEntity = artworkEntity;
	}

	@Override
	public String toString() {
		return "NominationEntity{" +
			(artworkId != 0 ? "artworkId=" + artworkId + "," : "") +
			(festivalId != 0 ? "festivalId=" + festivalId + "," : "") +
			(result != null ? " result=" + result + "," : "") +
			(festivalDetailEntity != null ? " festivalDetailEntity=" + festivalDetailEntity + "," : "") +
			(artworkEntity != null ? " artworkEntity=" + artworkEntity + "," : "") +
			"}";
	}

}