package com.browserweb.entity;

import java.io.Serializable;

public class AcceleratorCompatibleBrowserEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int acceleratorId;

	private int browserId;

	private int compatibleSinceYear;

	private BrowserEntity browserEntity;

	private WebClientAcceleratorEntity webClientAcceleratorEntity;

	public int getAcceleratorId() {
		return acceleratorId;
	}

	public void setAcceleratorId(int acceleratorId) {
		this.acceleratorId = acceleratorId;
	}

	public int getBrowserId() {
		return browserId;
	}

	public void setBrowserId(int browserId) {
		this.browserId = browserId;
	}

	public int getCompatibleSinceYear() {
		return compatibleSinceYear;
	}

	public void setCompatibleSinceYear(int compatibleSinceYear) {
		this.compatibleSinceYear = compatibleSinceYear;
	}

	public BrowserEntity getBrowserEntity() {
		return browserEntity;
	}

	public void setBrowserEntity(BrowserEntity browserEntity) {
		this.browserEntity = browserEntity;
	}

	public WebClientAcceleratorEntity getWebClientAcceleratorEntity() {
		return webClientAcceleratorEntity;
	}

	public void setWebClientAcceleratorEntity(WebClientAcceleratorEntity webClientAcceleratorEntity) {
		this.webClientAcceleratorEntity = webClientAcceleratorEntity;
	}

	@Override
	public String toString() {
		return "AcceleratorCompatibleBrowserEntity{" +
			(acceleratorId != 0 ? "acceleratorId=" + acceleratorId + "," : "") +
			(browserId != 0 ? "browserId=" + browserId + "," : "") +
			(compatibleSinceYear != 0 ? "compatibleSinceYear=" + compatibleSinceYear + "," : "") +
			(browserEntity != null ? " browserEntity=" + browserEntity + "," : "") +
			(webClientAcceleratorEntity != null ? " webClientAcceleratorEntity=" + webClientAcceleratorEntity + "," : "") +
			"}";
	}

}