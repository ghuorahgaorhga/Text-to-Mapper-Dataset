package com.epinions1.entity;

import java.io.Serializable;

public class ReviewEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int aId;

	private int uId;

	private int iId;

	private int rating;

	private int rank;

	private ItemEntity itemEntity;

	private UseracctEntity useracctEntity;

	public int getAId() {
		return aId;
	}

	public void setAId(int aId) {
		this.aId = aId;
	}

	public int getUId() {
		return uId;
	}

	public void setUId(int uId) {
		this.uId = uId;
	}

	public int getIId() {
		return iId;
	}

	public void setIId(int iId) {
		this.iId = iId;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public ItemEntity getItemEntity() {
		return itemEntity;
	}

	public void setItemEntity(ItemEntity itemEntity) {
		this.itemEntity = itemEntity;
	}

	public UseracctEntity getUseracctEntity() {
		return useracctEntity;
	}

	public void setUseracctEntity(UseracctEntity useracctEntity) {
		this.useracctEntity = useracctEntity;
	}

	@Override
	public String toString() {
		return "ReviewEntity{" +
			(aId != 0 ? "aId=" + aId + "," : "") +
			(uId != 0 ? "uId=" + uId + "," : "") +
			(iId != 0 ? "iId=" + iId + "," : "") +
			(rating != 0 ? "rating=" + rating + "," : "") +
			(rank != 0 ? "rank=" + rank + "," : "") +
			(itemEntity != null ? " itemEntity=" + itemEntity + "," : "") +
			(useracctEntity != null ? " useracctEntity=" + useracctEntity + "," : "") +
			"}";
	}

}