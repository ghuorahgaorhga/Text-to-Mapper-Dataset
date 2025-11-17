package com.tvshow.entity;

import java.io.Serializable;

public class CartoonEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double id;

	private String title;

	private String directedBy;

	private String writtenBy;

	private String originalAirDate;

	private Double productionCode;

	private String channel;

	private TvChannelEntity tvChannelEntity;

	public Double getId() {
		return id;
	}

	public void setId(Double id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDirectedBy() {
		return directedBy;
	}

	public void setDirectedBy(String directedBy) {
		this.directedBy = directedBy;
	}

	public String getWrittenBy() {
		return writtenBy;
	}

	public void setWrittenBy(String writtenBy) {
		this.writtenBy = writtenBy;
	}

	public String getOriginalAirDate() {
		return originalAirDate;
	}

	public void setOriginalAirDate(String originalAirDate) {
		this.originalAirDate = originalAirDate;
	}

	public Double getProductionCode() {
		return productionCode;
	}

	public void setProductionCode(Double productionCode) {
		this.productionCode = productionCode;
	}

	public String getChannel() {
		return channel;
	}

	public void setChannel(String channel) {
		this.channel = channel;
	}

	public TvChannelEntity getTvChannelEntity() {
		return tvChannelEntity;
	}

	public void setTvChannelEntity(TvChannelEntity tvChannelEntity) {
		this.tvChannelEntity = tvChannelEntity;
	}

	@Override
	public String toString() {
		return "CartoonEntity{" +
			(id != null ? " id=" + id + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(directedBy != null ? " directedBy=" + directedBy + "," : "") +
			(writtenBy != null ? " writtenBy=" + writtenBy + "," : "") +
			(originalAirDate != null ? " originalAirDate=" + originalAirDate + "," : "") +
			(productionCode != null ? " productionCode=" + productionCode + "," : "") +
			(channel != null ? " channel=" + channel + "," : "") +
			(tvChannelEntity != null ? " tvChannelEntity=" + tvChannelEntity + "," : "") +
			"}";
	}

}