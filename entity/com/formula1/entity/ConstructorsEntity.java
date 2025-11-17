package com.formula1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ConstructorsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int constructorId;

	private String constructorRef;

	private String name;

	private String nationality;

	private String url;

	private ArrayList<ConstructorstandingsEntity> constructorstandingsList;

	private ArrayList<ResultsEntity> resultsList;

	private ArrayList<ConstructorresultsEntity> constructorresultsList;

	private ArrayList<QualifyingEntity> qualifyingList;

	public int getConstructorId() {
		return constructorId;
	}

	public void setConstructorId(int constructorId) {
		this.constructorId = constructorId;
	}

	public String getConstructorRef() {
		return constructorRef;
	}

	public void setConstructorRef(String constructorRef) {
		this.constructorRef = constructorRef;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public ArrayList<ConstructorstandingsEntity> getConstructorstandingsList() {
		return constructorstandingsList;
	}

	public void setConstructorstandingsList(ArrayList<ConstructorstandingsEntity> constructorstandingsList) {
		this.constructorstandingsList = constructorstandingsList;
	}

	public ArrayList<ResultsEntity> getResultsList() {
		return resultsList;
	}

	public void setResultsList(ArrayList<ResultsEntity> resultsList) {
		this.resultsList = resultsList;
	}

	public ArrayList<ConstructorresultsEntity> getConstructorresultsList() {
		return constructorresultsList;
	}

	public void setConstructorresultsList(ArrayList<ConstructorresultsEntity> constructorresultsList) {
		this.constructorresultsList = constructorresultsList;
	}

	public ArrayList<QualifyingEntity> getQualifyingList() {
		return qualifyingList;
	}

	public void setQualifyingList(ArrayList<QualifyingEntity> qualifyingList) {
		this.qualifyingList = qualifyingList;
	}

	@Override
	public String toString() {
		return "ConstructorsEntity{" +
			(constructorId != 0 ? "constructorId=" + constructorId + "," : "") +
			(constructorRef != null ? " constructorRef=" + constructorRef + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(url != null ? " url=" + url + "," : "") +
			(constructorstandingsList != null ? " constructorstandingsList=" + constructorstandingsList + "," : "") +
			(resultsList != null ? " resultsList=" + resultsList + "," : "") +
			(constructorresultsList != null ? " constructorresultsList=" + constructorresultsList + "," : "") +
			(qualifyingList != null ? " qualifyingList=" + qualifyingList + "," : "") +
			"}";
	}

}