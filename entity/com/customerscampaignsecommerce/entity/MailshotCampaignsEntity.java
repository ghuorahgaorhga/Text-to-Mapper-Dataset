package com.customerscampaignsecommerce.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MailshotCampaignsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int mailshotId;

	private String productCategory;

	private String mailshotName;

	private String mailshotStartDate;

	private String mailshotEndDate;

	private ArrayList<MailshotCustomersEntity> mailshotCustomersList;

	public int getMailshotId() {
		return mailshotId;
	}

	public void setMailshotId(int mailshotId) {
		this.mailshotId = mailshotId;
	}

	public String getProductCategory() {
		return productCategory;
	}

	public void setProductCategory(String productCategory) {
		this.productCategory = productCategory;
	}

	public String getMailshotName() {
		return mailshotName;
	}

	public void setMailshotName(String mailshotName) {
		this.mailshotName = mailshotName;
	}

	public String getMailshotStartDate() {
		return mailshotStartDate;
	}

	public void setMailshotStartDate(String mailshotStartDate) {
		this.mailshotStartDate = mailshotStartDate;
	}

	public String getMailshotEndDate() {
		return mailshotEndDate;
	}

	public void setMailshotEndDate(String mailshotEndDate) {
		this.mailshotEndDate = mailshotEndDate;
	}

	public ArrayList<MailshotCustomersEntity> getMailshotCustomersList() {
		return mailshotCustomersList;
	}

	public void setMailshotCustomersList(ArrayList<MailshotCustomersEntity> mailshotCustomersList) {
		this.mailshotCustomersList = mailshotCustomersList;
	}

	@Override
	public String toString() {
		return "MailshotCampaignsEntity{" +
			(mailshotId != 0 ? "mailshotId=" + mailshotId + "," : "") +
			(productCategory != null ? " productCategory=" + productCategory + "," : "") +
			(mailshotName != null ? " mailshotName=" + mailshotName + "," : "") +
			(mailshotStartDate != null ? " mailshotStartDate=" + mailshotStartDate + "," : "") +
			(mailshotEndDate != null ? " mailshotEndDate=" + mailshotEndDate + "," : "") +
			(mailshotCustomersList != null ? " mailshotCustomersList=" + mailshotCustomersList + "," : "") +
			"}";
	}

}