package com.universityrank.entity;

import java.io.Serializable;

public class MajorRankingEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int rank;

	private int universityId;

	private int majorId;

	private MajorEntity majorEntity;

	private UniversityEntity universityEntity;

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public int getUniversityId() {
		return universityId;
	}

	public void setUniversityId(int universityId) {
		this.universityId = universityId;
	}

	public int getMajorId() {
		return majorId;
	}

	public void setMajorId(int majorId) {
		this.majorId = majorId;
	}

	public MajorEntity getMajorEntity() {
		return majorEntity;
	}

	public void setMajorEntity(MajorEntity majorEntity) {
		this.majorEntity = majorEntity;
	}

	public UniversityEntity getUniversityEntity() {
		return universityEntity;
	}

	public void setUniversityEntity(UniversityEntity universityEntity) {
		this.universityEntity = universityEntity;
	}

	@Override
	public String toString() {
		return "MajorRankingEntity{" +
			(rank != 0 ? "rank=" + rank + "," : "") +
			(universityId != 0 ? "universityId=" + universityId + "," : "") +
			(majorId != 0 ? "majorId=" + majorId + "," : "") +
			(majorEntity != null ? " majorEntity=" + majorEntity + "," : "") +
			(universityEntity != null ? " universityEntity=" + universityEntity + "," : "") +
			"}";
	}

}