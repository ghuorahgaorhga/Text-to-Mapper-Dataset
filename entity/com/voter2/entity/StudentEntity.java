package com.voter2.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StudentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stuID;

	private String lName;

	private String fname;

	private int age;

	private String sex;

	private int major;

	private int advisor;

	private String cityCode;

	private ArrayList<VotingRecordEntity> votingRecordList;

	public int getStuID() {
		return stuID;
	}

	public void setStuID(int stuID) {
		this.stuID = stuID;
	}

	public String getLName() {
		return lName;
	}

	public void setLName(String lName) {
		this.lName = lName;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getSex() {
		return sex;
	}

	public void setSex(String sex) {
		this.sex = sex;
	}

	public int getMajor() {
		return major;
	}

	public void setMajor(int major) {
		this.major = major;
	}

	public int getAdvisor() {
		return advisor;
	}

	public void setAdvisor(int advisor) {
		this.advisor = advisor;
	}

	public String getCityCode() {
		return cityCode;
	}

	public void setCityCode(String cityCode) {
		this.cityCode = cityCode;
	}

	public ArrayList<VotingRecordEntity> getVotingRecordList() {
		return votingRecordList;
	}

	public void setVotingRecordList(ArrayList<VotingRecordEntity> votingRecordList) {
		this.votingRecordList = votingRecordList;
	}

	@Override
	public String toString() {
		return "StudentEntity{" +
			(stuID != 0 ? "stuID=" + stuID + "," : "") +
			(lName != null ? " lName=" + lName + "," : "") +
			(fname != null ? " fname=" + fname + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(sex != null ? " sex=" + sex + "," : "") +
			(major != 0 ? "major=" + major + "," : "") +
			(advisor != 0 ? "advisor=" + advisor + "," : "") +
			(cityCode != null ? " cityCode=" + cityCode + "," : "") +
			(votingRecordList != null ? " votingRecordList=" + votingRecordList + "," : "") +
			"}";
	}

}