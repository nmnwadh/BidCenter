package com.auctionapi.api.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import java.util.Date;

@Entity
@Table(name = "naman_user_past_activity")

public class PastActivityEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "activity_id", nullable = false)
//	private int AuctionId;
	private int activityId;
    
	@Column(name = "user_id", nullable = false)
//	private String AuctionName;
	private int userId;
	
	@Column(name = "auction_id", nullable = false)
//	private String AuctionName;
	private int auctionId;
	
	@Column(name = "final_bid", nullable = false)
//	private int parentAuctionId;
	private double finalBid;
	 
	@Column(name = "status", nullable = false)
//	private String createdAt;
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
