package com.singer.entity;

import java.io.Serializable;

public class SongEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int songId;

	private String title;

	private int singerId;

	private Double sales;

	private Double highestPosition;

	private SingerEntity singerEntity;

	public int getSongId() {
		return songId;
	}

	public void setSongId(int songId) {
		this.songId = songId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getSingerId() {
		return singerId;
	}

	public void setSingerId(int singerId) {
		this.singerId = singerId;
	}

	public Double getSales() {
		return sales;
	}

	public void setSales(Double sales) {
		this.sales = sales;
	}

	public Double getHighestPosition() {
		return highestPosition;
	}

	public void setHighestPosition(Double highestPosition) {
		this.highestPosition = highestPosition;
	}

	public SingerEntity getSingerEntity() {
		return singerEntity;
	}

	public void setSingerEntity(SingerEntity singerEntity) {
		this.singerEntity = singerEntity;
	}

	@Override
	public String toString() {
		return "SongEntity{" +
			(songId != 0 ? "songId=" + songId + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(singerId != 0 ? "singerId=" + singerId + "," : "") +
			(sales != null ? " sales=" + sales + "," : "") +
			(highestPosition != null ? " highestPosition=" + highestPosition + "," : "") +
			(singerEntity != null ? " singerEntity=" + singerEntity + "," : "") +
			"}";
	}

}