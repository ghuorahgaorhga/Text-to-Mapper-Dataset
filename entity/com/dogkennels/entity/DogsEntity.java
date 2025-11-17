package com.dogkennels.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DogsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int dogId;

	private int ownerId;

	private String abandonedYn;

	private String breedCode;

	private String sizeCode;

	private String name;

	private String age;

	private String dateOfBirth;

	private String gender;

	private String weight;

	private String dateArrived;

	private String dateAdopted;

	private String dateDeparted;

	private OwnersEntity ownersEntity;

	private SizesEntity sizesEntity;

	private BreedsEntity breedsEntity;

	private ArrayList<TreatmentsEntity> treatmentsList;

	public int getDogId() {
		return dogId;
	}

	public void setDogId(int dogId) {
		this.dogId = dogId;
	}

	public int getOwnerId() {
		return ownerId;
	}

	public void setOwnerId(int ownerId) {
		this.ownerId = ownerId;
	}

	public String getAbandonedYn() {
		return abandonedYn;
	}

	public void setAbandonedYn(String abandonedYn) {
		this.abandonedYn = abandonedYn;
	}

	public String getBreedCode() {
		return breedCode;
	}

	public void setBreedCode(String breedCode) {
		this.breedCode = breedCode;
	}

	public String getSizeCode() {
		return sizeCode;
	}

	public void setSizeCode(String sizeCode) {
		this.sizeCode = sizeCode;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public String getDateArrived() {
		return dateArrived;
	}

	public void setDateArrived(String dateArrived) {
		this.dateArrived = dateArrived;
	}

	public String getDateAdopted() {
		return dateAdopted;
	}

	public void setDateAdopted(String dateAdopted) {
		this.dateAdopted = dateAdopted;
	}

	public String getDateDeparted() {
		return dateDeparted;
	}

	public void setDateDeparted(String dateDeparted) {
		this.dateDeparted = dateDeparted;
	}

	public OwnersEntity getOwnersEntity() {
		return ownersEntity;
	}

	public void setOwnersEntity(OwnersEntity ownersEntity) {
		this.ownersEntity = ownersEntity;
	}

	public SizesEntity getSizesEntity() {
		return sizesEntity;
	}

	public void setSizesEntity(SizesEntity sizesEntity) {
		this.sizesEntity = sizesEntity;
	}

	public BreedsEntity getBreedsEntity() {
		return breedsEntity;
	}

	public void setBreedsEntity(BreedsEntity breedsEntity) {
		this.breedsEntity = breedsEntity;
	}

	public ArrayList<TreatmentsEntity> getTreatmentsList() {
		return treatmentsList;
	}

	public void setTreatmentsList(ArrayList<TreatmentsEntity> treatmentsList) {
		this.treatmentsList = treatmentsList;
	}

	@Override
	public String toString() {
		return "DogsEntity{" +
			(dogId != 0 ? "dogId=" + dogId + "," : "") +
			(ownerId != 0 ? "ownerId=" + ownerId + "," : "") +
			(abandonedYn != null ? " abandonedYn=" + abandonedYn + "," : "") +
			(breedCode != null ? " breedCode=" + breedCode + "," : "") +
			(sizeCode != null ? " sizeCode=" + sizeCode + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(age != null ? " age=" + age + "," : "") +
			(dateOfBirth != null ? " dateOfBirth=" + dateOfBirth + "," : "") +
			(gender != null ? " gender=" + gender + "," : "") +
			(weight != null ? " weight=" + weight + "," : "") +
			(dateArrived != null ? " dateArrived=" + dateArrived + "," : "") +
			(dateAdopted != null ? " dateAdopted=" + dateAdopted + "," : "") +
			(dateDeparted != null ? " dateDeparted=" + dateDeparted + "," : "") +
			(ownersEntity != null ? " ownersEntity=" + ownersEntity + "," : "") +
			(sizesEntity != null ? " sizesEntity=" + sizesEntity + "," : "") +
			(breedsEntity != null ? " breedsEntity=" + breedsEntity + "," : "") +
			(treatmentsList != null ? " treatmentsList=" + treatmentsList + "," : "") +
			"}";
	}

}