package com.orchestra.entity;

import java.io.Serializable;

public class PerformanceEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int performanceId;

	private int orchestraId;

	private String type;

	private String date;

	private Double officialRatings;

	private String weeklyRank;

	private String share;

	private OrchestraEntity orchestraEntity;

	private ShowEntity showEntity;

	public int getPerformanceId() {
		return performanceId;
	}

	public void setPerformanceId(int performanceId) {
		this.performanceId = performanceId;
	}

	public int getOrchestraId() {
		return orchestraId;
	}

	public void setOrchestraId(int orchestraId) {
		this.orchestraId = orchestraId;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public Double getOfficialRatings() {
		return officialRatings;
	}

	public void setOfficialRatings(Double officialRatings) {
		this.officialRatings = officialRatings;
	}

	public String getWeeklyRank() {
		return weeklyRank;
	}

	public void setWeeklyRank(String weeklyRank) {
		this.weeklyRank = weeklyRank;
	}

	public String getShare() {
		return share;
	}

	public void setShare(String share) {
		this.share = share;
	}

	public OrchestraEntity getOrchestraEntity() {
		return orchestraEntity;
	}

	public void setOrchestraEntity(OrchestraEntity orchestraEntity) {
		this.orchestraEntity = orchestraEntity;
	}

	public ShowEntity getShowEntity() {
		return showEntity;
	}

	public void setShowEntity(ShowEntity showEntity) {
		this.showEntity = showEntity;
	}

	@Override
	public String toString() {
		return "PerformanceEntity{" +
			(performanceId != 0 ? "performanceId=" + performanceId + "," : "") +
			(orchestraId != 0 ? "orchestraId=" + orchestraId + "," : "") +
			(type != null ? " type=" + type + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(officialRatings != null ? " officialRatings=" + officialRatings + "," : "") +
			(weeklyRank != null ? " weeklyRank=" + weeklyRank + "," : "") +
			(share != null ? " share=" + share + "," : "") +
			(orchestraEntity != null ? " orchestraEntity=" + orchestraEntity + "," : "") +
			(showEntity != null ? " showEntity=" + showEntity + "," : "") +
			"}";
	}

}