package com.governmentshift.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ChannelsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int channelId;

	private String channelDetails;

	private ArrayList<CustomerInteractionsEntity> customerInteractionsList;

	public int getChannelId() {
		return channelId;
	}

	public void setChannelId(int channelId) {
		this.channelId = channelId;
	}

	public String getChannelDetails() {
		return channelDetails;
	}

	public void setChannelDetails(String channelDetails) {
		this.channelDetails = channelDetails;
	}

	public ArrayList<CustomerInteractionsEntity> getCustomerInteractionsList() {
		return customerInteractionsList;
	}

	public void setCustomerInteractionsList(ArrayList<CustomerInteractionsEntity> customerInteractionsList) {
		this.customerInteractionsList = customerInteractionsList;
	}

	@Override
	public String toString() {
		return "ChannelsEntity{" +
			(channelId != 0 ? "channelId=" + channelId + "," : "") +
			(channelDetails != null ? " channelDetails=" + channelDetails + "," : "") +
			(customerInteractionsList != null ? " customerInteractionsList=" + customerInteractionsList + "," : "") +
			"}";
	}

}