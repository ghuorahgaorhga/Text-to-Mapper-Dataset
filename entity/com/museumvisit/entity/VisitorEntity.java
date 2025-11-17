package com.museumvisit.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class VisitorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int iD;

	private String name;

	private int levelOfMembership;

	private int age;

	private ArrayList<VisitEntity> visitList;

	public int getID() {
		return iD;
	}

	public void setID(int iD) {
		this.iD = iD;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getLevelOfMembership() {
		return levelOfMembership;
	}

	public void setLevelOfMembership(int levelOfMembership) {
		this.levelOfMembership = levelOfMembership;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public ArrayList<VisitEntity> getVisitList() {
		return visitList;
	}

	public void setVisitList(ArrayList<VisitEntity> visitList) {
		this.visitList = visitList;
	}

	@Override
	public String toString() {
		return "VisitorEntity{" +
			(iD != 0 ? "iD=" + iD + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(levelOfMembership != 0 ? "levelOfMembership=" + levelOfMembership + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(visitList != null ? " visitList=" + visitList + "," : "") +
			"}";
	}

}