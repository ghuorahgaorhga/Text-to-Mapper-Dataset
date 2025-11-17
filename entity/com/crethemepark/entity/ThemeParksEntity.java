package com.crethemepark.entity;

import java.io.Serializable;

public class ThemeParksEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int themeParkId;

	private String themeParkDetails;

	private TouristAttractionsEntity touristAttractionsEntity;

	public int getThemeParkId() {
		return themeParkId;
	}

	public void setThemeParkId(int themeParkId) {
		this.themeParkId = themeParkId;
	}

	public String getThemeParkDetails() {
		return themeParkDetails;
	}

	public void setThemeParkDetails(String themeParkDetails) {
		this.themeParkDetails = themeParkDetails;
	}

	public TouristAttractionsEntity getTouristAttractionsEntity() {
		return touristAttractionsEntity;
	}

	public void setTouristAttractionsEntity(TouristAttractionsEntity touristAttractionsEntity) {
		this.touristAttractionsEntity = touristAttractionsEntity;
	}

	@Override
	public String toString() {
		return "ThemeParksEntity{" +
			(themeParkId != 0 ? "themeParkId=" + themeParkId + "," : "") +
			(themeParkDetails != null ? " themeParkDetails=" + themeParkDetails + "," : "") +
			(touristAttractionsEntity != null ? " touristAttractionsEntity=" + touristAttractionsEntity + "," : "") +
			"}";
	}

}