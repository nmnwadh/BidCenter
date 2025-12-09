package com.auctionapi.api.model;

import java.util.Date;

import javax.persistence.Column;

public class UpcomingAuctionRequestBody {
	private int upcomingId;
    
	private int auctionId;
	
	private String productName;
	 
	private double openingBit;
	
	private Date auctionDate;

	public int getUpcomingId() {
		return upcomingId;
	}

	public void setUpcomingId(int upcomingId) {
		this.upcomingId = upcomingId;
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

	public Double getOpeningBit() {
		return openingBit;
	}

	public void setOpeningBit(Double openingBit) {
		this.openingBit = openingBit;
	}
 
	public Date getAuctionDate() {
		return auctionDate;
	}

	public void setAuctionDate(Date auctionDate) {
		this.auctionDate = auctionDate;
	}
 

}
