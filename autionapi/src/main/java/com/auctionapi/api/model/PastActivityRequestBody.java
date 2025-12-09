package com.auctionapi.api.model;

import javax.persistence.Column;

public class PastActivityRequestBody {
	private int activityId;
    
	private int userId;
	
	private int auctionId;
	
	private double finalBid;
	 
	private String status;
	
	public int getActivityId() {
		return activityId;
	}

	public void setActivityId(int activityId) {
		this.activityId = activityId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getAuctionId() {
		return auctionId;
	}

	public void setAuctionId(int auctionId) {
		this.auctionId = auctionId;
	}

	public Double getFinalBid() {
		return finalBid;
	}

	public void setFinalBid(Double finalBid) {
		this.finalBid = finalBid;
	}
 
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	} 
 

}
