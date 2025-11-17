package com.planet1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class EmployeeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int employeeID;

	private String name;

	private String position;

	private Double salary;

	private String remarks;

	private ArrayList<ShipmentEntity> shipmentList;

	private ArrayList<HasClearanceEntity> hasClearanceList;

	public int getEmployeeID() {
		return employeeID;
	}

	public void setEmployeeID(int employeeID) {
		this.employeeID = employeeID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public ArrayList<ShipmentEntity> getShipmentList() {
		return shipmentList;
	}

	public void setShipmentList(ArrayList<ShipmentEntity> shipmentList) {
		this.shipmentList = shipmentList;
	}

	public ArrayList<HasClearanceEntity> getHasClearanceList() {
		return hasClearanceList;
	}

	public void setHasClearanceList(ArrayList<HasClearanceEntity> hasClearanceList) {
		this.hasClearanceList = hasClearanceList;
	}

	@Override
	public String toString() {
		return "EmployeeEntity{" +
			(employeeID != 0 ? "employeeID=" + employeeID + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(position != null ? " position=" + position + "," : "") +
			(salary != null ? " salary=" + salary + "," : "") +
			(remarks != null ? " remarks=" + remarks + "," : "") +
			(shipmentList != null ? " shipmentList=" + shipmentList + "," : "") +
			(hasClearanceList != null ? " hasClearanceList=" + hasClearanceList + "," : "") +
			"}";
	}

}