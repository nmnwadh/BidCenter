package com.auctionapi.api.model;

public class UserRequestBody {
	private int userId;

	 
	private String userName;
	 
	private int age;

//	private Date createdAt;
	private String contact_no;

	public int getUserId() {
//		return AuctionId;
		return userId;
	}

	public void setUserId(int userId) {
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
	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

//	public Date getCreatedAt() {
//		return createdAt;
//	}
//
//	public void setCreatedAt(Date createdAt) {
//		this.createdAt = createdAt;
//	}
	public String getContactNo() {
		return contact_no;
	}

	public void setContactNo(String contact_no) {
		this.contact_no = contact_no;
	}

 

}
