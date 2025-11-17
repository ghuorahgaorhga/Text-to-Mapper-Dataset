package com.productcatalog.entity;

import java.io.Serializable;

public class AttributeDefinitionsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int attributeId;

	private String attributeName;

	private String attributeDataType;

	public int getAttributeId() {
		return attributeId;
	}

	public void setAttributeId(int attributeId) {
		this.attributeId = attributeId;
	}

	public String getAttributeName() {
		return attributeName;
	}

	public void setAttributeName(String attributeName) {
		this.attributeName = attributeName;
	}

	public String getAttributeDataType() {
		return attributeDataType;
	}

	public void setAttributeDataType(String attributeDataType) {
		this.attributeDataType = attributeDataType;
	}

	@Override
	public String toString() {
		return "AttributeDefinitionsEntity{" +
			(attributeId != 0 ? "attributeId=" + attributeId + "," : "") +
			(attributeName != null ? " attributeName=" + attributeName + "," : "") +
			(attributeDataType != null ? " attributeDataType=" + attributeDataType + "," : "") +
			"}";
	}

}