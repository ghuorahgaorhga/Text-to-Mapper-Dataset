package com.hospital1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PhysicianEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int employeeID;

	private String name;

	private String position;

	private int sSN;

	private DepartmentEntity departmentEntity;

	private ArrayList<AffiliatedWithEntity> affiliatedWithList;

	private ArrayList<TrainedInEntity> trainedInList;

	private ArrayList<PatientEntity> patientList;

	private ArrayList<AppointmentEntity> appointmentList;

	private ArrayList<PrescribesEntity> prescribesList;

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

	public int getSSN() {
		return sSN;
	}

	public void setSSN(int sSN) {
		this.sSN = sSN;
	}

	public DepartmentEntity getDepartmentEntity() {
		return departmentEntity;
	}

	public void setDepartmentEntity(DepartmentEntity departmentEntity) {
		this.departmentEntity = departmentEntity;
	}

	public ArrayList<AffiliatedWithEntity> getAffiliatedWithList() {
		return affiliatedWithList;
	}

	public void setAffiliatedWithList(ArrayList<AffiliatedWithEntity> affiliatedWithList) {
		this.affiliatedWithList = affiliatedWithList;
	}

	public ArrayList<TrainedInEntity> getTrainedInList() {
		return trainedInList;
	}

	public void setTrainedInList(ArrayList<TrainedInEntity> trainedInList) {
		this.trainedInList = trainedInList;
	}

	public ArrayList<PatientEntity> getPatientList() {
		return patientList;
	}

	public void setPatientList(ArrayList<PatientEntity> patientList) {
		this.patientList = patientList;
	}

	public ArrayList<AppointmentEntity> getAppointmentList() {
		return appointmentList;
	}

	public void setAppointmentList(ArrayList<AppointmentEntity> appointmentList) {
		this.appointmentList = appointmentList;
	}

	public ArrayList<PrescribesEntity> getPrescribesList() {
		return prescribesList;
	}

	public void setPrescribesList(ArrayList<PrescribesEntity> prescribesList) {
		this.prescribesList = prescribesList;
	}

	public ArrayList<UndergoesEntity> getUndergoesList() {
		return undergoesList;
	}

	public void setUndergoesList(ArrayList<UndergoesEntity> undergoesList) {
		this.undergoesList = undergoesList;
	}

	@Override
	public String toString() {
		return "PhysicianEntity{" +
			(employeeID != 0 ? "employeeID=" + employeeID + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(position != null ? " position=" + position + "," : "") +
			(sSN != 0 ? "sSN=" + sSN + "," : "") +
			(departmentEntity != null ? " departmentEntity=" + departmentEntity + "," : "") +
			(affiliatedWithList != null ? " affiliatedWithList=" + affiliatedWithList + "," : "") +
			(trainedInList != null ? " trainedInList=" + trainedInList + "," : "") +
			(patientList != null ? " patientList=" + patientList + "," : "") +
			(appointmentList != null ? " appointmentList=" + appointmentList + "," : "") +
			(prescribesList != null ? " prescribesList=" + prescribesList + "," : "") +
			(undergoesList != null ? " undergoesList=" + undergoesList + "," : "") +
			"}";
	}

}