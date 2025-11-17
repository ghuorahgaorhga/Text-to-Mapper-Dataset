package com.twitter1.entity;

import java.io.Serializable;

public class FollowsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int f1;

	private int f2;

	public int getF1() {
		return f1;
	}

	public void setF1(int f1) {
		this.f1 = f1;
	}

	public int getF2() {
		return f2;
	}

	public void setF2(int f2) {
		this.f2 = f2;
	}

	@Override
	public String toString() {
		return "FollowsEntity{" +
			(f1 != 0 ? "f1=" + f1 + "," : "") +
			(f2 != 0 ? "f2=" + f2 + "," : "") +
			"}";
	}

}