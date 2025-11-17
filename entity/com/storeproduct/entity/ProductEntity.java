package com.storeproduct.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProductEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int productId;

	private String product;

	private String dimensions;

	private Double dpi;

	private Double pagesPerMinuteColor;

	private String maxPageSize;

	private String interface_;

	private ArrayList<StoreEntity> storeList;

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProduct() {
		return product;
	}

	public void setProduct(String product) {
		this.product = product;
	}

	public String getDimensions() {
		return dimensions;
	}

	public void setDimensions(String dimensions) {
		this.dimensions = dimensions;
	}

	public Double getDpi() {
		return dpi;
	}

	public void setDpi(Double dpi) {
		this.dpi = dpi;
	}

	public Double getPagesPerMinuteColor() {
		return pagesPerMinuteColor;
	}

	public void setPagesPerMinuteColor(Double pagesPerMinuteColor) {
		this.pagesPerMinuteColor = pagesPerMinuteColor;
	}

	public String getMaxPageSize() {
		return maxPageSize;
	}

	public void setMaxPageSize(String maxPageSize) {
		this.maxPageSize = maxPageSize;
	}

	public String getInterface_() {
		return interface_;
	}

	public void setInterface_(String interface_) {
		this.interface_ = interface_;
	}

	public ArrayList<StoreEntity> getStoreList() {
		return storeList;
	}

	public void setStoreList(ArrayList<StoreEntity> storeList) {
		this.storeList = storeList;
	}

	@Override
	public String toString() {
		return "ProductEntity{" +
			(productId != 0 ? "productId=" + productId + "," : "") +
			(product != null ? " product=" + product + "," : "") +
			(dimensions != null ? " dimensions=" + dimensions + "," : "") +
			(dpi != null ? " dpi=" + dpi + "," : "") +
			(pagesPerMinuteColor != null ? " pagesPerMinuteColor=" + pagesPerMinuteColor + "," : "") +
			(maxPageSize != null ? " maxPageSize=" + maxPageSize + "," : "") +
			(interface_ != null ? " interface_=" + interface_ + "," : "") +
			(storeList != null ? " storeList=" + storeList + "," : "") +
			"}";
	}

}