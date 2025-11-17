package com.tvshow.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TvChannelEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String id;

	private String seriesName;

	private String country;

	private String language;

	private String content;

	private String pixelAspectRatioPar;

	private String hightDefinitionTv;

	private String payPerViewPpv;

	private String packageOption;

	private ArrayList<TvSeriesEntity> tvSeriesList;

	private ArrayList<CartoonEntity> cartoonList;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getSeriesName() {
		return seriesName;
	}

	public void setSeriesName(String seriesName) {
		this.seriesName = seriesName;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getPixelAspectRatioPar() {
		return pixelAspectRatioPar;
	}

	public void setPixelAspectRatioPar(String pixelAspectRatioPar) {
		this.pixelAspectRatioPar = pixelAspectRatioPar;
	}

	public String getHightDefinitionTv() {
		return hightDefinitionTv;
	}

	public void setHightDefinitionTv(String hightDefinitionTv) {
		this.hightDefinitionTv = hightDefinitionTv;
	}

	public String getPayPerViewPpv() {
		return payPerViewPpv;
	}

	public void setPayPerViewPpv(String payPerViewPpv) {
		this.payPerViewPpv = payPerViewPpv;
	}

	public String getPackageOption() {
		return packageOption;
	}

	public void setPackageOption(String packageOption) {
		this.packageOption = packageOption;
	}

	public ArrayList<TvSeriesEntity> getTvSeriesList() {
		return tvSeriesList;
	}

	public void setTvSeriesList(ArrayList<TvSeriesEntity> tvSeriesList) {
		this.tvSeriesList = tvSeriesList;
	}

	public ArrayList<CartoonEntity> getCartoonList() {
		return cartoonList;
	}

	public void setCartoonList(ArrayList<CartoonEntity> cartoonList) {
		this.cartoonList = cartoonList;
	}

	@Override
	public String toString() {
		return "TvChannelEntity{" +
			(id != null ? " id=" + id + "," : "") +
			(seriesName != null ? " seriesName=" + seriesName + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(language != null ? " language=" + language + "," : "") +
			(content != null ? " content=" + content + "," : "") +
			(pixelAspectRatioPar != null ? " pixelAspectRatioPar=" + pixelAspectRatioPar + "," : "") +
			(hightDefinitionTv != null ? " hightDefinitionTv=" + hightDefinitionTv + "," : "") +
			(payPerViewPpv != null ? " payPerViewPpv=" + payPerViewPpv + "," : "") +
			(packageOption != null ? " packageOption=" + packageOption + "," : "") +
			(tvSeriesList != null ? " tvSeriesList=" + tvSeriesList + "," : "") +
			(cartoonList != null ? " cartoonList=" + cartoonList + "," : "") +
			"}";
	}

}