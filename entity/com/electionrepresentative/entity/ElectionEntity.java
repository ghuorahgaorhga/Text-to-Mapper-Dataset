package com.electionrepresentative.entity;

import java.io.Serializable;

public class ElectionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int electionId;

	private int representativeId;

	private String date;

	private Double votes;

	private Double votePercent;

	private Double seats;

	private Double place;

	private RepresentativeEntity representativeEntity;

	public int getElectionId() {
		return electionId;
	}

	public void setElectionId(int electionId) {
		this.electionId = electionId;
	}

	public int getRepresentativeId() {
		return representativeId;
	}

	public void setRepresentativeId(int representativeId) {
		this.representativeId = representativeId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public Double getVotes() {
		return votes;
	}

	public void setVotes(Double votes) {
		this.votes = votes;
	}

	public Double getVotePercent() {
		return votePercent;
	}

	public void setVotePercent(Double votePercent) {
		this.votePercent = votePercent;
	}

	public Double getSeats() {
		return seats;
	}

	public void setSeats(Double seats) {
		this.seats = seats;
	}

	public Double getPlace() {
		return place;
	}

	public void setPlace(Double place) {
		this.place = place;
	}

	public RepresentativeEntity getRepresentativeEntity() {
		return representativeEntity;
	}

	public void setRepresentativeEntity(RepresentativeEntity representativeEntity) {
		this.representativeEntity = representativeEntity;
	}

	@Override
	public String toString() {
		return "ElectionEntity{" +
			(electionId != 0 ? "electionId=" + electionId + "," : "") +
			(representativeId != 0 ? "representativeId=" + representativeId + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(votes != null ? " votes=" + votes + "," : "") +
			(votePercent != null ? " votePercent=" + votePercent + "," : "") +
			(seats != null ? " seats=" + seats + "," : "") +
			(place != null ? " place=" + place + "," : "") +
			(representativeEntity != null ? " representativeEntity=" + representativeEntity + "," : "") +
			"}";
	}

}