package com.customersandproductscontacts.entity;

import java.io.Serializable;

public class ContactsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int contactId;

	private int customerId;

	private String gender;

	private String firstName;

	private String lastName;

	private String contactPhone;

	public int getContactId() {
		return contactId;
	}

	public void setContactId(int contactId) {
		this.contactId = contactId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getContactPhone() {
		return contactPhone;
	}

	public void setContactPhone(String contactPhone) {
		this.contactPhone = contactPhone;
	}

	@Override
	public String toString() {
		return "ContactsEntity{" +
			(contactId != 0 ? "contactId=" + contactId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(gender != null ? " gender=" + gender + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(contactPhone != null ? " contactPhone=" + contactPhone + "," : "") +
			"}";
	}

}