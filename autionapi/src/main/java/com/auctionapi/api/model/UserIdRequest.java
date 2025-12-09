package com.auctionapi.api.model;

public class UserIdRequest {
	private int userId;
//	private int AuctionId;

	 

	public int getAuctionId() {
		return userId;
//		return AuctionId;
	}

	public void setAuctionId(int userId) {
//		this.AuctionId = AuctionId;
		this.userId = userId;
	}
}
