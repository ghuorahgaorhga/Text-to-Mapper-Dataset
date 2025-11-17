package com.crethemepark.entity;

import java.io.Serializable;

public class StreetMarketsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int marketId;

	private String marketDetails;

	private TouristAttractionsEntity touristAttractionsEntity;

	public int getMarketId() {
		return marketId;
	}

	public void setMarketId(int marketId) {
		this.marketId = marketId;
	}

	public String getMarketDetails() {
		return marketDetails;
	}

	public void setMarketDetails(String marketDetails) {
		this.marketDetails = marketDetails;
	}

	public TouristAttractionsEntity getTouristAttractionsEntity() {
		return touristAttractionsEntity;
	}

	public void setTouristAttractionsEntity(TouristAttractionsEntity touristAttractionsEntity) {
		this.touristAttractionsEntity = touristAttractionsEntity;
	}

	@Override
	public String toString() {
		return "StreetMarketsEntity{" +
			(marketId != 0 ? "marketId=" + marketId + "," : "") +
			(marketDetails != null ? " marketDetails=" + marketDetails + "," : "") +
			(touristAttractionsEntity != null ? " touristAttractionsEntity=" + touristAttractionsEntity + "," : "") +
			"}";
	}

}