package com.auctionapi.api.entity;

import java.util.Date;

import javax.persistence.*;

@Entity
@Table(name = "naman_users")
public class AuctionEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "user_id", nullable = false)
//	private int AuctionId;
	private int userId;
    
	@Column(name = "user_name", nullable = false)
//	private String AuctionName;
	private String user_name;
	@Column(name = "age", nullable = false)
//	private int parentAuctionId;
	private int age;
	 
	@Column(name = "contact_no", nullable = false)
//	private String createdAt;
	private String contact_no;
	
	@Column(name = "Govt_Id", nullable = false)
	private String GovtId;

	public int getAuctionId() {
		return userId;
	}

	public void setAuctionId(int AuctionId) {
		this.userId = AuctionId;
	}

	public String getAuctionName() {
		return user_name;
	}

	public void setAuctionName(String AuctionName) {
		this.user_name = AuctionName;
	}

	public int getParentAuctionId() {
		return age;
	}

	public void setParentAuctionId(int parentAuctionId) {
		this.age = parentAuctionId;
	}

	public String getCreatedAt() {
		return contact_no;
	}

	public void setCreatedAt(String createdAt) {
		this.contact_no = createdAt;
	}
 
	public String getGovtId() {
		return GovtId;
	}

	public void setGovtId(String GovtId) {
		this.GovtId = GovtId;
	}
 

}
