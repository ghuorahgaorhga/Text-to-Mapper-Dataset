package com.phone1.entity;

import java.io.Serializable;

public class PhoneEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String companyName;

	private String hardwareModelName;

	private String accreditationType;

	private String accreditationLevel;

	private String date;

	private String chipModel;

	private String screenMode;

	private ChipModelEntity chipModelEntity;

	private ScreenModeEntity screenModeEntity;

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getHardwareModelName() {
		return hardwareModelName;
	}

	public void setHardwareModelName(String hardwareModelName) {
		this.hardwareModelName = hardwareModelName;
	}

	public String getAccreditationType() {
		return accreditationType;
	}

	public void setAccreditationType(String accreditationType) {
		this.accreditationType = accreditationType;
	}

	public String getAccreditationLevel() {
		return accreditationLevel;
	}

	public void setAccreditationLevel(String accreditationLevel) {
		this.accreditationLevel = accreditationLevel;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getChipModel() {
		return chipModel;
	}

	public void setChipModel(String chipModel) {
		this.chipModel = chipModel;
	}

	public String getScreenMode() {
		return screenMode;
	}

	public void setScreenMode(String screenMode) {
		this.screenMode = screenMode;
	}

	public ChipModelEntity getChipModelEntity() {
		return chipModelEntity;
	}

	public void setChipModelEntity(ChipModelEntity chipModelEntity) {
		this.chipModelEntity = chipModelEntity;
	}

	public ScreenModeEntity getScreenModeEntity() {
		return screenModeEntity;
	}

	public void setScreenModeEntity(ScreenModeEntity screenModeEntity) {
		this.screenModeEntity = screenModeEntity;
	}

	@Override
	public String toString() {
		return "PhoneEntity{" +
			(companyName != null ? " companyName=" + companyName + "," : "") +
			(hardwareModelName != null ? " hardwareModelName=" + hardwareModelName + "," : "") +
			(accreditationType != null ? " accreditationType=" + accreditationType + "," : "") +
			(accreditationLevel != null ? " accreditationLevel=" + accreditationLevel + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(chipModel != null ? " chipModel=" + chipModel + "," : "") +
			(screenMode != null ? " screenMode=" + screenMode + "," : "") +
			(chipModelEntity != null ? " chipModelEntity=" + chipModelEntity + "," : "") +
			(screenModeEntity != null ? " screenModeEntity=" + screenModeEntity + "," : "") +
			"}";
	}

}