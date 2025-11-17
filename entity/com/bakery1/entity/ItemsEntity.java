package com.bakery1.entity;

import java.io.Serializable;

public class ItemsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int receipt;

	private int ordinal;

	private String item;

	private GoodsEntity goodsEntity;

	public int getReceipt() {
		return receipt;
	}

	public void setReceipt(int receipt) {
		this.receipt = receipt;
	}

	public int getOrdinal() {
		return ordinal;
	}

	public void setOrdinal(int ordinal) {
		this.ordinal = ordinal;
	}

	public String getItem() {
		return item;
	}

	public void setItem(String item) {
		this.item = item;
	}

	public GoodsEntity getGoodsEntity() {
		return goodsEntity;
	}

	public void setGoodsEntity(GoodsEntity goodsEntity) {
		this.goodsEntity = goodsEntity;
	}

	@Override
	public String toString() {
		return "ItemsEntity{" +
			(receipt != 0 ? "receipt=" + receipt + "," : "") +
			(ordinal != 0 ? "ordinal=" + ordinal + "," : "") +
			(item != null ? " item=" + item + "," : "") +
			(goodsEntity != null ? " goodsEntity=" + goodsEntity + "," : "") +
			"}";
	}

}