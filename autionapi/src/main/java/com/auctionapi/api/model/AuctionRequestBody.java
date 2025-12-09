package com.auctionapi.api.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

public class AuctionRequestBody {
 
//	private int AuctionId;
//
//	 
//	private String AuctionName;
//	 
//	private int parentAuctionId;
	private int userId;

	 
	private String userName;
	 
	private int age;

//	private Date createdAt;
	private String contact_no;

	public int getAuctionId() {
//		return AuctionId;
		return userId;
	}

	public void setAuctionId(int userId) {
		this.userId = userId;
	}

//	public String getAuctionName() {
//		return AuctionName;
//	}
//
//	public void setAuctionName(String AuctionName) {
//		this.AuctionName = AuctionName;
//	}
//
//	public int getParentAuctionId() {
//		return parentAuctionId;
//	}
//
//	public void setParentAuctionId(int parentAuctionId) {
//		this.parentAuctionId = parentAuctionId;
//	}
	public String getAuctionName() {
		return userName;
	}

	public void setAuctionName(String userName) {
		this.userName = userName;
	}

	public int getParentAuctionId() {
		return age;
	}

	public void setParentAuctionId(int age) {
		this.age = age;
	}

//	public Date getCreatedAt() {
//		return createdAt;
//	}
//
//	public void setCreatedAt(Date createdAt) {
//		this.createdAt = createdAt;
//	}
	public String getCreatedAt() {
		return contact_no;
	}

	public void setCreatedAt(String contact_no) {
		this.contact_no = contact_no;
	}

 

}
