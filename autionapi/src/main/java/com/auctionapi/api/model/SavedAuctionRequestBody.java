package com.auctionapi.api.model;

import javax.persistence.Column;

public class SavedAuctionRequestBody {
	private int savedId;
    
	private int auctionId;
	
	private String productName;
	 
	private String status;
	
	public int getSavedId() {
		return savedId;
	}

	public void setSavedId(int savedId) {
		this.savedId = savedId;
	}

	public int getAuctionId() {
		return auctionId;
	}

	public void setAuctionId(int auctionId) {
		this.auctionId = auctionId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	} 

}
