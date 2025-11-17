package com.proteininstitute.entity;

import java.io.Serializable;

public class ProteinEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String commonName;

	private String proteinName;

	private Double divergenceFromHumanLineage;

	private String accessionNumber;

	private Double sequenceLength;

	private String sequenceIdentityToHumanProtein;

	private String institutionId;

	private InstitutionEntity institutionEntity;

	public String getCommonName() {
		return commonName;
	}

	public void setCommonName(String commonName) {
		this.commonName = commonName;
	}

	public String getProteinName() {
		return proteinName;
	}

	public void setProteinName(String proteinName) {
		this.proteinName = proteinName;
	}

	public Double getDivergenceFromHumanLineage() {
		return divergenceFromHumanLineage;
	}

	public void setDivergenceFromHumanLineage(Double divergenceFromHumanLineage) {
		this.divergenceFromHumanLineage = divergenceFromHumanLineage;
	}

	public String getAccessionNumber() {
		return accessionNumber;
	}

	public void setAccessionNumber(String accessionNumber) {
		this.accessionNumber = accessionNumber;
	}

	public Double getSequenceLength() {
		return sequenceLength;
	}

	public void setSequenceLength(Double sequenceLength) {
		this.sequenceLength = sequenceLength;
	}

	public String getSequenceIdentityToHumanProtein() {
		return sequenceIdentityToHumanProtein;
	}

	public void setSequenceIdentityToHumanProtein(String sequenceIdentityToHumanProtein) {
		this.sequenceIdentityToHumanProtein = sequenceIdentityToHumanProtein;
	}

	public String getInstitutionId() {
		return institutionId;
	}

	public void setInstitutionId(String institutionId) {
		this.institutionId = institutionId;
	}

	public InstitutionEntity getInstitutionEntity() {
		return institutionEntity;
	}

	public void setInstitutionEntity(InstitutionEntity institutionEntity) {
		this.institutionEntity = institutionEntity;
	}

	@Override
	public String toString() {
		return "ProteinEntity{" +
			(commonName != null ? " commonName=" + commonName + "," : "") +
			(proteinName != null ? " proteinName=" + proteinName + "," : "") +
			(divergenceFromHumanLineage != null ? " divergenceFromHumanLineage=" + divergenceFromHumanLineage + "," : "") +
			(accessionNumber != null ? " accessionNumber=" + accessionNumber + "," : "") +
			(sequenceLength != null ? " sequenceLength=" + sequenceLength + "," : "") +
			(sequenceIdentityToHumanProtein != null ? " sequenceIdentityToHumanProtein=" + sequenceIdentityToHumanProtein + "," : "") +
			(institutionId != null ? " institutionId=" + institutionId + "," : "") +
			(institutionEntity != null ? " institutionEntity=" + institutionEntity + "," : "") +
			"}";
	}

}