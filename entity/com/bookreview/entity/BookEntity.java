package com.bookreview.entity;

import java.io.Serializable;

public class BookEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int bookId;

	private String title;

	private String type;

	private int pages;

	private int chapters;

	private String audio;

	private String release;

	private ReviewEntity reviewEntity;

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public int getPages() {
		return pages;
	}

	public void setPages(int pages) {
		this.pages = pages;
	}

	public int getChapters() {
		return chapters;
	}

	public void setChapters(int chapters) {
		this.chapters = chapters;
	}

	public String getAudio() {
		return audio;
	}

	public void setAudio(String audio) {
		this.audio = audio;
	}

	public String getRelease() {
		return release;
	}

	public void setRelease(String release) {
		this.release = release;
	}

	public ReviewEntity getReviewEntity() {
		return reviewEntity;
	}

	public void setReviewEntity(ReviewEntity reviewEntity) {
		this.reviewEntity = reviewEntity;
	}

	@Override
	public String toString() {
		return "BookEntity{" +
			(bookId != 0 ? "bookId=" + bookId + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(type != null ? " type=" + type + "," : "") +
			(pages != 0 ? "pages=" + pages + "," : "") +
			(chapters != 0 ? "chapters=" + chapters + "," : "") +
			(audio != null ? " audio=" + audio + "," : "") +
			(release != null ? " release=" + release + "," : "") +
			(reviewEntity != null ? " reviewEntity=" + reviewEntity + "," : "") +
			"}";
	}

}