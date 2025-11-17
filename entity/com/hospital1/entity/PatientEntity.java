package com.hospital1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PatientEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int sSN;

	private String name;

	private String address;

	private String phone;

	private int insuranceID;

	private int pCP;

	private PhysicianEntity physicianEntity;

	private ArrayList<AppointmentEntity> appointmentList;

	private ArrayList<PrescribesEntity> prescribesList;

	private StayEntity stayEntity;

	private ArrayList<UndergoesEntity> undergoesList;

	public int getSSN() {
		return sSN;
	}

	public void setSSN(int sSN) {
		this.sSN = sSN;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public int getInsuranceID() {
		return insuranceID;
	}

	public void setInsuranceID(int insuranceID) {
		this.insuranceID = insuranceID;
	}

	public int getPCP() {
		return pCP;
	}

	public void setPCP(int pCP) {
		this.pCP = pCP;
	}

	public PhysicianEntity getPhysicianEntity() {
		return physicianEntity;
	}

	public void setPhysicianEntity(PhysicianEntity physicianEntity) {
		this.physicianEntity = physicianEntity;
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

	public StayEntity getStayEntity() {
		return stayEntity;
	}

	public void setStayEntity(StayEntity stayEntity) {
		this.stayEntity = stayEntity;
	}

	public ArrayList<UndergoesEntity> getUndergoesList() {
		return undergoesList;
	}

	public void setUndergoesList(ArrayList<UndergoesEntity> undergoesList) {
		this.undergoesList = undergoesList;
	}

	@Override
	public String toString() {
		return "PatientEntity{" +
			(sSN != 0 ? "sSN=" + sSN + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(address != null ? " address=" + address + "," : "") +
			(phone != null ? " phone=" + phone + "," : "") +
			(insuranceID != 0 ? "insuranceID=" + insuranceID + "," : "") +
			(pCP != 0 ? "pCP=" + pCP + "," : "") +
			(physicianEntity != null ? " physicianEntity=" + physicianEntity + "," : "") +
			(appointmentList != null ? " appointmentList=" + appointmentList + "," : "") +
			(prescribesList != null ? " prescribesList=" + prescribesList + "," : "") +
			(stayEntity != null ? " stayEntity=" + stayEntity + "," : "") +
			(undergoesList != null ? " undergoesList=" + undergoesList + "," : "") +
			"}";
	}

}