package com.culturecompany.entity;

import java.io.Serializable;

public class CultureCompanyEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String companyName;

	private String type;

	private String incorporatedIn;

	private Double groupEquityShareholding;

	private String bookClubId;

	private String movieId;

	private MovieEntity movieEntity;

	private BookClubEntity bookClubEntity;

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getIncorporatedIn() {
		return incorporatedIn;
	}

	public void setIncorporatedIn(String incorporatedIn) {
		this.incorporatedIn = incorporatedIn;
	}

	public Double getGroupEquityShareholding() {
		return groupEquityShareholding;
	}

	public void setGroupEquityShareholding(Double groupEquityShareholding) {
		this.groupEquityShareholding = groupEquityShareholding;
	}

	public String getBookClubId() {
		return bookClubId;
	}

	public void setBookClubId(String bookClubId) {
		this.bookClubId = bookClubId;
	}

	public String getMovieId() {
		return movieId;
	}

	public void setMovieId(String movieId) {
		this.movieId = movieId;
	}

	public MovieEntity getMovieEntity() {
		return movieEntity;
	}

	public void setMovieEntity(MovieEntity movieEntity) {
		this.movieEntity = movieEntity;
	}

	public BookClubEntity getBookClubEntity() {
		return bookClubEntity;
	}

	public void setBookClubEntity(BookClubEntity bookClubEntity) {
		this.bookClubEntity = bookClubEntity;
	}

	@Override
	public String toString() {
		return "CultureCompanyEntity{" +
			(companyName != null ? " companyName=" + companyName + "," : "") +
			(type != null ? " type=" + type + "," : "") +
			(incorporatedIn != null ? " incorporatedIn=" + incorporatedIn + "," : "") +
			(groupEquityShareholding != null ? " groupEquityShareholding=" + groupEquityShareholding + "," : "") +
			(bookClubId != null ? " bookClubId=" + bookClubId + "," : "") +
			(movieId != null ? " movieId=" + movieId + "," : "") +
			(movieEntity != null ? " movieEntity=" + movieEntity + "," : "") +
			(bookClubEntity != null ? " bookClubEntity=" + bookClubEntity + "," : "") +
			"}";
	}

}