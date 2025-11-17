package com.twitter1.entity;

import java.io.Serializable;

public class TweetsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private long id;

	private int uid;

	private String text;

	private String createdate;

	private UserProfilesEntity userProfilesEntity;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public int getUid() {
		return uid;
	}

	public void setUid(int uid) {
		this.uid = uid;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getCreatedate() {
		return createdate;
	}

	public void setCreatedate(String createdate) {
		this.createdate = createdate;
	}

	public UserProfilesEntity getUserProfilesEntity() {
		return userProfilesEntity;
	}

	public void setUserProfilesEntity(UserProfilesEntity userProfilesEntity) {
		this.userProfilesEntity = userProfilesEntity;
	}

	@Override
	public String toString() {
		return "TweetsEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(uid != 0 ? "uid=" + uid + "," : "") +
			(text != null ? " text=" + text + "," : "") +
			(createdate != null ? " createdate=" + createdate + "," : "") +
			(userProfilesEntity != null ? " userProfilesEntity=" + userProfilesEntity + "," : "") +
			"}";
	}

}