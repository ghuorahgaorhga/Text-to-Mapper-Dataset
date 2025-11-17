package com.customerscampaignsecommerce.entity;

import java.io.Serializable;

public class MailshotCustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int mailshotId;

	private int customerId;

	private String outcomeCode;

	private String mailshotCustomerDate;

	private MailshotCampaignsEntity mailshotCampaignsEntity;

	private CustomersEntity customersEntity;

	public int getMailshotId() {
		return mailshotId;
	}

	public void setMailshotId(int mailshotId) {
		this.mailshotId = mailshotId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getOutcomeCode() {
		return outcomeCode;
	}

	public void setOutcomeCode(String outcomeCode) {
		this.outcomeCode = outcomeCode;
	}

	public String getMailshotCustomerDate() {
		return mailshotCustomerDate;
	}

	public void setMailshotCustomerDate(String mailshotCustomerDate) {
		this.mailshotCustomerDate = mailshotCustomerDate;
	}

	public MailshotCampaignsEntity getMailshotCampaignsEntity() {
		return mailshotCampaignsEntity;
	}

	public void setMailshotCampaignsEntity(MailshotCampaignsEntity mailshotCampaignsEntity) {
		this.mailshotCampaignsEntity = mailshotCampaignsEntity;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	@Override
	public String toString() {
		return "MailshotCustomersEntity{" +
			(mailshotId != 0 ? "mailshotId=" + mailshotId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(outcomeCode != null ? " outcomeCode=" + outcomeCode + "," : "") +
			(mailshotCustomerDate != null ? " mailshotCustomerDate=" + mailshotCustomerDate + "," : "") +
			(mailshotCampaignsEntity != null ? " mailshotCampaignsEntity=" + mailshotCampaignsEntity + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			"}";
	}

}