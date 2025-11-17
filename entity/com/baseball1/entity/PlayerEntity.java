package com.baseball1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PlayerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String playerId;

	private Double birthYear;

	private Double birthMonth;

	private Double birthDay;

	private String birthCountry;

	private String birthState;

	private String birthCity;

	private Double deathYear;

	private Double deathMonth;

	private Double deathDay;

	private String deathCountry;

	private String deathState;

	private String deathCity;

	private String nameFirst;

	private String nameLast;

	private String nameGiven;

	private Double weight;

	private Double height;

	private String bats;

	private String thrw;

	private String debut;

	private String finalGame;

	private String retroId;

	private String bbrefId;

	private ArrayList<AllStarEntity> allStarList;

	private ArrayList<AppearancesEntity> appearancesList;

	private ArrayList<ManagerAwardEntity> managerAwardList;

	private ArrayList<PlayerAwardEntity> playerAwardList;

	private ArrayList<PlayerAwardVoteEntity> playerAwardVoteList;

	private ArrayList<BattingEntity> battingList;

	private ArrayList<BattingPostseasonEntity> battingPostseasonList;

	private ArrayList<PlayerCollegeEntity> playerCollegeList;

	private ArrayList<FieldingEntity> fieldingList;

	private ArrayList<FieldingOutfieldEntity> fieldingOutfieldList;

	private ArrayList<HallOfFameEntity> hallOfFameList;

	private ArrayList<FieldingPostseasonEntity> fieldingPostseasonList;

	public String getPlayerId() {
		return playerId;
	}

	public void setPlayerId(String playerId) {
		this.playerId = playerId;
	}

	public Double getBirthYear() {
		return birthYear;
	}

	public void setBirthYear(Double birthYear) {
		this.birthYear = birthYear;
	}

	public Double getBirthMonth() {
		return birthMonth;
	}

	public void setBirthMonth(Double birthMonth) {
		this.birthMonth = birthMonth;
	}

	public Double getBirthDay() {
		return birthDay;
	}

	public void setBirthDay(Double birthDay) {
		this.birthDay = birthDay;
	}

	public String getBirthCountry() {
		return birthCountry;
	}

	public void setBirthCountry(String birthCountry) {
		this.birthCountry = birthCountry;
	}

	public String getBirthState() {
		return birthState;
	}

	public void setBirthState(String birthState) {
		this.birthState = birthState;
	}

	public String getBirthCity() {
		return birthCity;
	}

	public void setBirthCity(String birthCity) {
		this.birthCity = birthCity;
	}

	public Double getDeathYear() {
		return deathYear;
	}

	public void setDeathYear(Double deathYear) {
		this.deathYear = deathYear;
	}

	public Double getDeathMonth() {
		return deathMonth;
	}

	public void setDeathMonth(Double deathMonth) {
		this.deathMonth = deathMonth;
	}

	public Double getDeathDay() {
		return deathDay;
	}

	public void setDeathDay(Double deathDay) {
		this.deathDay = deathDay;
	}

	public String getDeathCountry() {
		return deathCountry;
	}

	public void setDeathCountry(String deathCountry) {
		this.deathCountry = deathCountry;
	}

	public String getDeathState() {
		return deathState;
	}

	public void setDeathState(String deathState) {
		this.deathState = deathState;
	}

	public String getDeathCity() {
		return deathCity;
	}

	public void setDeathCity(String deathCity) {
		this.deathCity = deathCity;
	}

	public String getNameFirst() {
		return nameFirst;
	}

	public void setNameFirst(String nameFirst) {
		this.nameFirst = nameFirst;
	}

	public String getNameLast() {
		return nameLast;
	}

	public void setNameLast(String nameLast) {
		this.nameLast = nameLast;
	}

	public String getNameGiven() {
		return nameGiven;
	}

	public void setNameGiven(String nameGiven) {
		this.nameGiven = nameGiven;
	}

	public Double getWeight() {
		return weight;
	}

	public void setWeight(Double weight) {
		this.weight = weight;
	}

	public Double getHeight() {
		return height;
	}

	public void setHeight(Double height) {
		this.height = height;
	}

	public String getBats() {
		return bats;
	}

	public void setBats(String bats) {
		this.bats = bats;
	}

	public String getThrw() {
		return thrw;
	}

	public void setThrw(String thrw) {
		this.thrw = thrw;
	}

	public String getDebut() {
		return debut;
	}

	public void setDebut(String debut) {
		this.debut = debut;
	}

	public String getFinalGame() {
		return finalGame;
	}

	public void setFinalGame(String finalGame) {
		this.finalGame = finalGame;
	}

	public String getRetroId() {
		return retroId;
	}

	public void setRetroId(String retroId) {
		this.retroId = retroId;
	}

	public String getBbrefId() {
		return bbrefId;
	}

	public void setBbrefId(String bbrefId) {
		this.bbrefId = bbrefId;
	}

	public ArrayList<AllStarEntity> getAllStarList() {
		return allStarList;
	}

	public void setAllStarList(ArrayList<AllStarEntity> allStarList) {
		this.allStarList = allStarList;
	}

	public ArrayList<AppearancesEntity> getAppearancesList() {
		return appearancesList;
	}

	public void setAppearancesList(ArrayList<AppearancesEntity> appearancesList) {
		this.appearancesList = appearancesList;
	}

	public ArrayList<ManagerAwardEntity> getManagerAwardList() {
		return managerAwardList;
	}

	public void setManagerAwardList(ArrayList<ManagerAwardEntity> managerAwardList) {
		this.managerAwardList = managerAwardList;
	}

	public ArrayList<PlayerAwardEntity> getPlayerAwardList() {
		return playerAwardList;
	}

	public void setPlayerAwardList(ArrayList<PlayerAwardEntity> playerAwardList) {
		this.playerAwardList = playerAwardList;
	}

	public ArrayList<PlayerAwardVoteEntity> getPlayerAwardVoteList() {
		return playerAwardVoteList;
	}

	public void setPlayerAwardVoteList(ArrayList<PlayerAwardVoteEntity> playerAwardVoteList) {
		this.playerAwardVoteList = playerAwardVoteList;
	}

	public ArrayList<BattingEntity> getBattingList() {
		return battingList;
	}

	public void setBattingList(ArrayList<BattingEntity> battingList) {
		this.battingList = battingList;
	}

	public ArrayList<BattingPostseasonEntity> getBattingPostseasonList() {
		return battingPostseasonList;
	}

	public void setBattingPostseasonList(ArrayList<BattingPostseasonEntity> battingPostseasonList) {
		this.battingPostseasonList = battingPostseasonList;
	}

	public ArrayList<PlayerCollegeEntity> getPlayerCollegeList() {
		return playerCollegeList;
	}

	public void setPlayerCollegeList(ArrayList<PlayerCollegeEntity> playerCollegeList) {
		this.playerCollegeList = playerCollegeList;
	}

	public ArrayList<FieldingEntity> getFieldingList() {
		return fieldingList;
	}

	public void setFieldingList(ArrayList<FieldingEntity> fieldingList) {
		this.fieldingList = fieldingList;
	}

	public ArrayList<FieldingOutfieldEntity> getFieldingOutfieldList() {
		return fieldingOutfieldList;
	}

	public void setFieldingOutfieldList(ArrayList<FieldingOutfieldEntity> fieldingOutfieldList) {
		this.fieldingOutfieldList = fieldingOutfieldList;
	}

	public ArrayList<HallOfFameEntity> getHallOfFameList() {
		return hallOfFameList;
	}

	public void setHallOfFameList(ArrayList<HallOfFameEntity> hallOfFameList) {
		this.hallOfFameList = hallOfFameList;
	}

	public ArrayList<FieldingPostseasonEntity> getFieldingPostseasonList() {
		return fieldingPostseasonList;
	}

	public void setFieldingPostseasonList(ArrayList<FieldingPostseasonEntity> fieldingPostseasonList) {
		this.fieldingPostseasonList = fieldingPostseasonList;
	}

	@Override
	public String toString() {
		return "PlayerEntity{" +
			(playerId != null ? " playerId=" + playerId + "," : "") +
			(birthYear != null ? " birthYear=" + birthYear + "," : "") +
			(birthMonth != null ? " birthMonth=" + birthMonth + "," : "") +
			(birthDay != null ? " birthDay=" + birthDay + "," : "") +
			(birthCountry != null ? " birthCountry=" + birthCountry + "," : "") +
			(birthState != null ? " birthState=" + birthState + "," : "") +
			(birthCity != null ? " birthCity=" + birthCity + "," : "") +
			(deathYear != null ? " deathYear=" + deathYear + "," : "") +
			(deathMonth != null ? " deathMonth=" + deathMonth + "," : "") +
			(deathDay != null ? " deathDay=" + deathDay + "," : "") +
			(deathCountry != null ? " deathCountry=" + deathCountry + "," : "") +
			(deathState != null ? " deathState=" + deathState + "," : "") +
			(deathCity != null ? " deathCity=" + deathCity + "," : "") +
			(nameFirst != null ? " nameFirst=" + nameFirst + "," : "") +
			(nameLast != null ? " nameLast=" + nameLast + "," : "") +
			(nameGiven != null ? " nameGiven=" + nameGiven + "," : "") +
			(weight != null ? " weight=" + weight + "," : "") +
			(height != null ? " height=" + height + "," : "") +
			(bats != null ? " bats=" + bats + "," : "") +
			(thrw != null ? " thrw=" + thrw + "," : "") +
			(debut != null ? " debut=" + debut + "," : "") +
			(finalGame != null ? " finalGame=" + finalGame + "," : "") +
			(retroId != null ? " retroId=" + retroId + "," : "") +
			(bbrefId != null ? " bbrefId=" + bbrefId + "," : "") +
			(allStarList != null ? " allStarList=" + allStarList + "," : "") +
			(appearancesList != null ? " appearancesList=" + appearancesList + "," : "") +
			(managerAwardList != null ? " managerAwardList=" + managerAwardList + "," : "") +
			(playerAwardList != null ? " playerAwardList=" + playerAwardList + "," : "") +
			(playerAwardVoteList != null ? " playerAwardVoteList=" + playerAwardVoteList + "," : "") +
			(battingList != null ? " battingList=" + battingList + "," : "") +
			(battingPostseasonList != null ? " battingPostseasonList=" + battingPostseasonList + "," : "") +
			(playerCollegeList != null ? " playerCollegeList=" + playerCollegeList + "," : "") +
			(fieldingList != null ? " fieldingList=" + fieldingList + "," : "") +
			(fieldingOutfieldList != null ? " fieldingOutfieldList=" + fieldingOutfieldList + "," : "") +
			(hallOfFameList != null ? " hallOfFameList=" + hallOfFameList + "," : "") +
			(fieldingPostseasonList != null ? " fieldingPostseasonList=" + fieldingPostseasonList + "," : "") +
			"}";
	}

}