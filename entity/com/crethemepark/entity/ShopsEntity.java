package com.crethemepark.entity;

import java.io.Serializable;

public class ShopsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int shopId;

	private String shopDetails;

	private TouristAttractionsEntity touristAttractionsEntity;

	public int getShopId() {
		return shopId;
	}

	public void setShopId(int shopId) {
		this.shopId = shopId;
	}

	public String getShopDetails() {
		return shopDetails;
	}

	public void setShopDetails(String shopDetails) {
		this.shopDetails = shopDetails;
	}

	public TouristAttractionsEntity getTouristAttractionsEntity() {
		return touristAttractionsEntity;
	}

	public void setTouristAttractionsEntity(TouristAttractionsEntity touristAttractionsEntity) {
		this.touristAttractionsEntity = touristAttractionsEntity;
	}

	@Override
	public String toString() {
		return "ShopsEntity{" +
			(shopId != 0 ? "shopId=" + shopId + "," : "") +
			(shopDetails != null ? " shopDetails=" + shopDetails + "," : "") +
			(touristAttractionsEntity != null ? " touristAttractionsEntity=" + touristAttractionsEntity + "," : "") +
			"}";
	}

}