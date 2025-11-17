package com.planet1.entity;

import java.io.Serializable;

public class HasClearanceEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int employee;

	private int planet;

	private int level;

	private PlanetEntity planetEntity;

	private EmployeeEntity employeeEntity;

	public int getEmployee() {
		return employee;
	}

	public void setEmployee(int employee) {
		this.employee = employee;
	}

	public int getPlanet() {
		return planet;
	}

	public void setPlanet(int planet) {
		this.planet = planet;
	}

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	public PlanetEntity getPlanetEntity() {
		return planetEntity;
	}

	public void setPlanetEntity(PlanetEntity planetEntity) {
		this.planetEntity = planetEntity;
	}

	public EmployeeEntity getEmployeeEntity() {
		return employeeEntity;
	}

	public void setEmployeeEntity(EmployeeEntity employeeEntity) {
		this.employeeEntity = employeeEntity;
	}

	@Override
	public String toString() {
		return "HasClearanceEntity{" +
			(employee != 0 ? "employee=" + employee + "," : "") +
			(planet != 0 ? "planet=" + planet + "," : "") +
			(level != 0 ? "level=" + level + "," : "") +
			(planetEntity != null ? " planetEntity=" + planetEntity + "," : "") +
			(employeeEntity != null ? " employeeEntity=" + employeeEntity + "," : "") +
			"}";
	}

}