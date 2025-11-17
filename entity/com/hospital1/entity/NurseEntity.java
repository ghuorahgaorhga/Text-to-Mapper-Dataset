package com.hospital1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class NurseEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int employeeID;

	private String name;

	private String position;

	private boolean registered;

	private int sSN;

	private ArrayList<AppointmentEntity> appointmentList;

	private ArrayList<OnCallEntity> onCallList;

	private ArrayList<UndergoesEntity> undergoesList;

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

	public boolean getRegistered() {
		return registered;
	}

	public void setRegistered(boolean registered) {
		this.registered = registered;
	}

	public int getSSN() {
		return sSN;
	}

	public void setSSN(int sSN) {
		this.sSN = sSN;
	}

	public ArrayList<AppointmentEntity> getAppointmentList() {
		return appointmentList;
	}

	public void setAppointmentList(ArrayList<AppointmentEntity> appointmentList) {
		this.appointmentList = appointmentList;
	}

	public ArrayList<OnCallEntity> getOnCallList() {
		return onCallList;
	}

	public void setOnCallList(ArrayList<OnCallEntity> onCallList) {
		this.onCallList = onCallList;
	}

	public ArrayList<UndergoesEntity> getUndergoesList() {
		return undergoesList;
	}

	public void setUndergoesList(ArrayList<UndergoesEntity> undergoesList) {
		this.undergoesList = undergoesList;
	}

	@Override
	public String toString() {
		return "NurseEntity{" +
			(employeeID != 0 ? "employeeID=" + employeeID + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(position != null ? " position=" + position + "," : "") +
			(registered != false ? "registered=" + registered + "," : "") +
			(sSN != 0 ? "sSN=" + sSN + "," : "") +
			(appointmentList != null ? " appointmentList=" + appointmentList + "," : "") +
			(onCallList != null ? " onCallList=" + onCallList + "," : "") +
			(undergoesList != null ? " undergoesList=" + undergoesList + "," : "") +
			"}";
	}

}