package com.bakery1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class GoodsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String id;

	private String flavor;

	private String food;

	private Double price;

	private ArrayList<ItemsEntity> itemsList;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getFlavor() {
		return flavor;
	}

	public void setFlavor(String flavor) {
		this.flavor = flavor;
	}

	public String getFood() {
		return food;
	}

	public void setFood(String food) {
		this.food = food;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public ArrayList<ItemsEntity> getItemsList() {
		return itemsList;
	}

	public void setItemsList(ArrayList<ItemsEntity> itemsList) {
		this.itemsList = itemsList;
	}

	@Override
	public String toString() {
		return "GoodsEntity{" +
			(id != null ? " id=" + id + "," : "") +
			(flavor != null ? " flavor=" + flavor + "," : "") +
			(food != null ? " food=" + food + "," : "") +
			(price != null ? " price=" + price + "," : "") +
			(itemsList != null ? " itemsList=" + itemsList + "," : "") +
			"}";
	}

}