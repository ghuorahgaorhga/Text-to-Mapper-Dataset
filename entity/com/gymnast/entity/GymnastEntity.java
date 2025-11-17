package com.gymnast.entity;

import java.io.Serializable;

public class GymnastEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int gymnastId;

	private Double floorExercisePoints;

	private Double pommelHorsePoints;

	private Double ringsPoints;

	private Double vaultPoints;

	private Double parallelBarsPoints;

	private Double horizontalBarPoints;

	private Double totalPoints;

	private PeopleEntity peopleEntity;

	public int getGymnastId() {
		return gymnastId;
	}

	public void setGymnastId(int gymnastId) {
		this.gymnastId = gymnastId;
	}

	public Double getFloorExercisePoints() {
		return floorExercisePoints;
	}

	public void setFloorExercisePoints(Double floorExercisePoints) {
		this.floorExercisePoints = floorExercisePoints;
	}

	public Double getPommelHorsePoints() {
		return pommelHorsePoints;
	}

	public void setPommelHorsePoints(Double pommelHorsePoints) {
		this.pommelHorsePoints = pommelHorsePoints;
	}

	public Double getRingsPoints() {
		return ringsPoints;
	}

	public void setRingsPoints(Double ringsPoints) {
		this.ringsPoints = ringsPoints;
	}

	public Double getVaultPoints() {
		return vaultPoints;
	}

	public void setVaultPoints(Double vaultPoints) {
		this.vaultPoints = vaultPoints;
	}

	public Double getParallelBarsPoints() {
		return parallelBarsPoints;
	}

	public void setParallelBarsPoints(Double parallelBarsPoints) {
		this.parallelBarsPoints = parallelBarsPoints;
	}

	public Double getHorizontalBarPoints() {
		return horizontalBarPoints;
	}

	public void setHorizontalBarPoints(Double horizontalBarPoints) {
		this.horizontalBarPoints = horizontalBarPoints;
	}

	public Double getTotalPoints() {
		return totalPoints;
	}

	public void setTotalPoints(Double totalPoints) {
		this.totalPoints = totalPoints;
	}

	public PeopleEntity getPeopleEntity() {
		return peopleEntity;
	}

	public void setPeopleEntity(PeopleEntity peopleEntity) {
		this.peopleEntity = peopleEntity;
	}

	@Override
	public String toString() {
		return "GymnastEntity{" +
			(gymnastId != 0 ? "gymnastId=" + gymnastId + "," : "") +
			(floorExercisePoints != null ? " floorExercisePoints=" + floorExercisePoints + "," : "") +
			(pommelHorsePoints != null ? " pommelHorsePoints=" + pommelHorsePoints + "," : "") +
			(ringsPoints != null ? " ringsPoints=" + ringsPoints + "," : "") +
			(vaultPoints != null ? " vaultPoints=" + vaultPoints + "," : "") +
			(parallelBarsPoints != null ? " parallelBarsPoints=" + parallelBarsPoints + "," : "") +
			(horizontalBarPoints != null ? " horizontalBarPoints=" + horizontalBarPoints + "," : "") +
			(totalPoints != null ? " totalPoints=" + totalPoints + "," : "") +
			(peopleEntity != null ? " peopleEntity=" + peopleEntity + "," : "") +
			"}";
	}

}