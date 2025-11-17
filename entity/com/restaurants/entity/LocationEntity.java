package com.restaurants.entity;

import java.io.Serializable;

public class LocationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int rESTAURANTId;

	private int hOUSENumber;

	private String sTREETName;

	private String cITYName;

	private RestaurantEntity restaurantEntity;

	private GeographicEntity geographicEntity;

	public int getRESTAURANTId() {
		return rESTAURANTId;
	}

	public void setRESTAURANTId(int rESTAURANTId) {
		this.rESTAURANTId = rESTAURANTId;
	}

	public int getHOUSENumber() {
		return hOUSENumber;
	}

	public void setHOUSENumber(int hOUSENumber) {
		this.hOUSENumber = hOUSENumber;
	}

	public String getSTREETName() {
		return sTREETName;
	}

	public void setSTREETName(String sTREETName) {
		this.sTREETName = sTREETName;
	}

	public String getCITYName() {
		return cITYName;
	}

	public void setCITYName(String cITYName) {
		this.cITYName = cITYName;
	}

	public RestaurantEntity getRestaurantEntity() {
		return restaurantEntity;
	}

	public void setRestaurantEntity(RestaurantEntity restaurantEntity) {
		this.restaurantEntity = restaurantEntity;
	}

	public GeographicEntity getGeographicEntity() {
		return geographicEntity;
	}

	public void setGeographicEntity(GeographicEntity geographicEntity) {
		this.geographicEntity = geographicEntity;
	}

	@Override
	public String toString() {
		return "LocationEntity{" +
			(rESTAURANTId != 0 ? "rESTAURANTId=" + rESTAURANTId + "," : "") +
			(hOUSENumber != 0 ? "hOUSENumber=" + hOUSENumber + "," : "") +
			(sTREETName != null ? " sTREETName=" + sTREETName + "," : "") +
			(cITYName != null ? " cITYName=" + cITYName + "," : "") +
			(restaurantEntity != null ? " restaurantEntity=" + restaurantEntity + "," : "") +
			(geographicEntity != null ? " geographicEntity=" + geographicEntity + "," : "") +
			"}";
	}

}