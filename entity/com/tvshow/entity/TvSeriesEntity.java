package com.tvshow.entity;

import java.io.Serializable;

public class TvSeriesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double id;

	private String episode;

	private String airDate;

	private String rating;

	private Double share;

	private String ratingShare;

	private String viewersM;

	private Double weeklyRank;

	private String channel;

	private TvChannelEntity tvChannelEntity;

	public Double getId() {
		return id;
	}

	public void setId(Double id) {
		this.id = id;
	}

	public String getEpisode() {
		return episode;
	}

	public void setEpisode(String episode) {
		this.episode = episode;
	}

	public String getAirDate() {
		return airDate;
	}

	public void setAirDate(String airDate) {
		this.airDate = airDate;
	}

	public String getRating() {
		return rating;
	}

	public void setRating(String rating) {
		this.rating = rating;
	}

	public Double getShare() {
		return share;
	}

	public void setShare(Double share) {
		this.share = share;
	}

	public String getRatingShare() {
		return ratingShare;
	}

	public void setRatingShare(String ratingShare) {
		this.ratingShare = ratingShare;
	}

	public String getViewersM() {
		return viewersM;
	}

	public void setViewersM(String viewersM) {
		this.viewersM = viewersM;
	}

	public Double getWeeklyRank() {
		return weeklyRank;
	}

	public void setWeeklyRank(Double weeklyRank) {
		this.weeklyRank = weeklyRank;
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
		return "TvSeriesEntity{" +
			(id != null ? " id=" + id + "," : "") +
			(episode != null ? " episode=" + episode + "," : "") +
			(airDate != null ? " airDate=" + airDate + "," : "") +
			(rating != null ? " rating=" + rating + "," : "") +
			(share != null ? " share=" + share + "," : "") +
			(ratingShare != null ? " ratingShare=" + ratingShare + "," : "") +
			(viewersM != null ? " viewersM=" + viewersM + "," : "") +
			(weeklyRank != null ? " weeklyRank=" + weeklyRank + "," : "") +
			(channel != null ? " channel=" + channel + "," : "") +
			(tvChannelEntity != null ? " tvChannelEntity=" + tvChannelEntity + "," : "") +
			"}";
	}

}