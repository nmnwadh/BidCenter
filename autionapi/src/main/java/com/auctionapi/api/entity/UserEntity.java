package com.auctionapi.api.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "naman_users")

public class UserEntity {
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

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return user_name;
	}

	public void setUserName(String userName) {
		this.user_name = userName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getContactNo() {
		return contact_no;
	}

	public void setContactNo(String contact_no) {
		this.contact_no = contact_no;
	}
 
	public String getGovtId() {
		return GovtId;
	}

	public void setGovtId(String GovtId) {
		this.GovtId = GovtId;
	}
 

}
