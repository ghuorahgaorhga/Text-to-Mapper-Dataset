package com.academic.entity;

import java.io.Serializable;

public class OrganizationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String continent;

	private String homepage;

	private String name;

	private int oid;

	public String getContinent() {
		return continent;
	}

	public void setContinent(String continent) {
		this.continent = continent;
	}

	public String getHomepage() {
		return homepage;
	}

	public void setHomepage(String homepage) {
		this.homepage = homepage;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getOid() {
		return oid;
	}

	public void setOid(int oid) {
		this.oid = oid;
	}

	@Override
	public String toString() {
		return "OrganizationEntity{" +
			(continent != null ? " continent=" + continent + "," : "") +
			(homepage != null ? " homepage=" + homepage + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(oid != 0 ? "oid=" + oid + "," : "") +
			"}";
	}

}