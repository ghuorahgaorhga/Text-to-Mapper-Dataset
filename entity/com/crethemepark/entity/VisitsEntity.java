package com.crethemepark.entity;

import java.io.Serializable;

public class VisitsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int visitId;

	private int touristAttractionId;

	private int touristId;

	private String visitDate;

	private String visitDetails;

	private VisitorsEntity visitorsEntity;

	private TouristAttractionsEntity touristAttractionsEntity;

	public int getVisitId() {
		return visitId;
	}

	public void setVisitId(int visitId) {
		this.visitId = visitId;
	}

	public int getTouristAttractionId() {
		return touristAttractionId;
	}

	public void setTouristAttractionId(int touristAttractionId) {
		this.touristAttractionId = touristAttractionId;
	}

	public int getTouristId() {
		return touristId;
	}

	public void setTouristId(int touristId) {
		this.touristId = touristId;
	}

	public String getVisitDate() {
		return visitDate;
	}

	public void setVisitDate(String visitDate) {
		this.visitDate = visitDate;
	}

	public String getVisitDetails() {
		return visitDetails;
	}

	public void setVisitDetails(String visitDetails) {
		this.visitDetails = visitDetails;
	}

	public VisitorsEntity getVisitorsEntity() {
		return visitorsEntity;
	}

	public void setVisitorsEntity(VisitorsEntity visitorsEntity) {
		this.visitorsEntity = visitorsEntity;
	}

	public TouristAttractionsEntity getTouristAttractionsEntity() {
		return touristAttractionsEntity;
	}

	public void setTouristAttractionsEntity(TouristAttractionsEntity touristAttractionsEntity) {
		this.touristAttractionsEntity = touristAttractionsEntity;
	}

	@Override
	public String toString() {
		return "VisitsEntity{" +
			(visitId != 0 ? "visitId=" + visitId + "," : "") +
			(touristAttractionId != 0 ? "touristAttractionId=" + touristAttractionId + "," : "") +
			(touristId != 0 ? "touristId=" + touristId + "," : "") +
			(visitDate != null ? " visitDate=" + visitDate + "," : "") +
			(visitDetails != null ? " visitDetails=" + visitDetails + "," : "") +
			(visitorsEntity != null ? " visitorsEntity=" + visitorsEntity + "," : "") +
			(touristAttractionsEntity != null ? " touristAttractionsEntity=" + touristAttractionsEntity + "," : "") +
			"}";
	}

}