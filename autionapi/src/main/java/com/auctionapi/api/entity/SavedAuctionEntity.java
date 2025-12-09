package com.auctionapi.api.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import java.util.Date;

@Entity
@Table(name = "naman_user_saved_auctions")

public class SavedAuctionEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "saved_id", nullable = false)
//	private int AuctionId;
	private int savedId;
    
	@Column(name = "auction_id", nullable = false)
//	private String AuctionName;
	private int auctionId;
	
	@Column(name = "product_name", nullable = false)
//	private int parentAuctionId;
	private String productName;
	 
	@Column(name = "status", nullable = false)
//	private String createdAt;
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
