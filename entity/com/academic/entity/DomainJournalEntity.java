package com.academic.entity;

import java.io.Serializable;

public class DomainJournalEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int did;

	private int jid;

	public int getDid() {
		return did;
	}

	public void setDid(int did) {
		this.did = did;
	}

	public int getJid() {
		return jid;
	}

	public void setJid(int jid) {
		this.jid = jid;
	}

	@Override
	public String toString() {
		return "DomainJournalEntity{" +
			(did != 0 ? "did=" + did + "," : "") +
			(jid != 0 ? "jid=" + jid + "," : "") +
			"}";
	}

}