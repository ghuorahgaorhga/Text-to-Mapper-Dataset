package com.employeehireevaluation.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class EmployeeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int employeeId;

	private String name;

	private int age;

	private String city;

	private HiringEntity hiringEntity;

	private ArrayList<EvaluationEntity> evaluationList;

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public HiringEntity getHiringEntity() {
		return hiringEntity;
	}

	public void setHiringEntity(HiringEntity hiringEntity) {
		this.hiringEntity = hiringEntity;
	}

	public ArrayList<EvaluationEntity> getEvaluationList() {
		return evaluationList;
	}

	public void setEvaluationList(ArrayList<EvaluationEntity> evaluationList) {
		this.evaluationList = evaluationList;
	}

	@Override
	public String toString() {
		return "EmployeeEntity{" +
			(employeeId != 0 ? "employeeId=" + employeeId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(hiringEntity != null ? " hiringEntity=" + hiringEntity + "," : "") +
			(evaluationList != null ? " evaluationList=" + evaluationList + "," : "") +
			"}";
	}

}