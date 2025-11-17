package com.customerscampaignsecommerce.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String paymentMethod;

	private String customerName;

	private String customerPhone;

	private String customerEmail;

	private String customerAddress;

	private String customerLogin;

	private String customerPassword;

	private ArrayList<CustomerAddressesEntity> customerAddressesList;

	private ArrayList<CustomerOrdersEntity> customerOrdersList;

	private ArrayList<MailshotCustomersEntity> mailshotCustomersList;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerPhone() {
		return customerPhone;
	}

	public void setCustomerPhone(String customerPhone) {
		this.customerPhone = customerPhone;
	}

	public String getCustomerEmail() {
		return customerEmail;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public String getCustomerAddress() {
		return customerAddress;
	}

	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}

	public String getCustomerLogin() {
		return customerLogin;
	}

	public void setCustomerLogin(String customerLogin) {
		this.customerLogin = customerLogin;
	}

	public String getCustomerPassword() {
		return customerPassword;
	}

	public void setCustomerPassword(String customerPassword) {
		this.customerPassword = customerPassword;
	}

	public ArrayList<CustomerAddressesEntity> getCustomerAddressesList() {
		return customerAddressesList;
	}

	public void setCustomerAddressesList(ArrayList<CustomerAddressesEntity> customerAddressesList) {
		this.customerAddressesList = customerAddressesList;
	}

	public ArrayList<CustomerOrdersEntity> getCustomerOrdersList() {
		return customerOrdersList;
	}

	public void setCustomerOrdersList(ArrayList<CustomerOrdersEntity> customerOrdersList) {
		this.customerOrdersList = customerOrdersList;
	}

	public ArrayList<MailshotCustomersEntity> getMailshotCustomersList() {
		return mailshotCustomersList;
	}

	public void setMailshotCustomersList(ArrayList<MailshotCustomersEntity> mailshotCustomersList) {
		this.mailshotCustomersList = mailshotCustomersList;
	}

	@Override
	public String toString() {
		return "CustomersEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(paymentMethod != null ? " paymentMethod=" + paymentMethod + "," : "") +
			(customerName != null ? " customerName=" + customerName + "," : "") +
			(customerPhone != null ? " customerPhone=" + customerPhone + "," : "") +
			(customerEmail != null ? " customerEmail=" + customerEmail + "," : "") +
			(customerAddress != null ? " customerAddress=" + customerAddress + "," : "") +
			(customerLogin != null ? " customerLogin=" + customerLogin + "," : "") +
			(customerPassword != null ? " customerPassword=" + customerPassword + "," : "") +
			(customerAddressesList != null ? " customerAddressesList=" + customerAddressesList + "," : "") +
			(customerOrdersList != null ? " customerOrdersList=" + customerOrdersList + "," : "") +
			(mailshotCustomersList != null ? " mailshotCustomersList=" + mailshotCustomersList + "," : "") +
			"}";
	}

}