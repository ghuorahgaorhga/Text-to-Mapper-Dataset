package com.twitter1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class UserProfilesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int uid;

	private String name;

	private String email;

	private int partitionid;

	private int followers;

	private ArrayList<UserProfilesEntity> userProfilesList;

	private ArrayList<TweetsEntity> tweetsList;

	public int getUid() {
		return uid;
	}

	public void setUid(int uid) {
		this.uid = uid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getPartitionid() {
		return partitionid;
	}

	public void setPartitionid(int partitionid) {
		this.partitionid = partitionid;
	}

	public int getFollowers() {
		return followers;
	}

	public void setFollowers(int followers) {
		this.followers = followers;
	}

	public ArrayList<UserProfilesEntity> getUserProfilesList() {
		return userProfilesList;
	}

	public void setUserProfilesList(ArrayList<UserProfilesEntity> userProfilesList) {
		this.userProfilesList = userProfilesList;
	}

	public ArrayList<TweetsEntity> getTweetsList() {
		return tweetsList;
	}

	public void setTweetsList(ArrayList<TweetsEntity> tweetsList) {
		this.tweetsList = tweetsList;
	}

	@Override
	public String toString() {
		return "UserProfilesEntity{" +
			(uid != 0 ? "uid=" + uid + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(email != null ? " email=" + email + "," : "") +
			(partitionid != 0 ? "partitionid=" + partitionid + "," : "") +
			(followers != 0 ? "followers=" + followers + "," : "") +
			(userProfilesList != null ? " userProfilesList=" + userProfilesList + "," : "") +
			(tweetsList != null ? " tweetsList=" + tweetsList + "," : "") +
			"}";
	}

}