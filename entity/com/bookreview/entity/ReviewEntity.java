package com.bookreview.entity;

import java.io.Serializable;

public class ReviewEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int reviewId;

	private int bookId;

	private Double rating;

	private Double readersInMillion;

	private int rank;

	private BookEntity bookEntity;

	public int getReviewId() {
		return reviewId;
	}

	public void setReviewId(int reviewId) {
		this.reviewId = reviewId;
	}

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}

	public Double getReadersInMillion() {
		return readersInMillion;
	}

	public void setReadersInMillion(Double readersInMillion) {
		this.readersInMillion = readersInMillion;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public BookEntity getBookEntity() {
		return bookEntity;
	}

	public void setBookEntity(BookEntity bookEntity) {
		this.bookEntity = bookEntity;
	}

	@Override
	public String toString() {
		return "ReviewEntity{" +
			(reviewId != 0 ? "reviewId=" + reviewId + "," : "") +
			(bookId != 0 ? "bookId=" + bookId + "," : "") +
			(rating != null ? " rating=" + rating + "," : "") +
			(readersInMillion != null ? " readersInMillion=" + readersInMillion + "," : "") +
			(rank != 0 ? "rank=" + rank + "," : "") +
			(bookEntity != null ? " bookEntity=" + bookEntity + "," : "") +
			"}";
	}

}