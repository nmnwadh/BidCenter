package com.auctionapi.api.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import java.util.Date;

@Entity
@Table(name = "naman_upcoming_auctions")

public class UpcomingAuctionEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "upcoming_id", nullable = false)
//	private int AuctionId;
	private int upcomingId;
    
	@Column(name = "auction_id", nullable = false)
//	private String AuctionName;
	private int auctionId;
	
	@Column(name = "product_name", nullable = false)
//	private int parentAuctionId;
	private String productName;
	 
	@Column(name = "opening_bit", nullable = false)
//	private String createdAt;
	private double openingBit;
	
	@Column(name = "auction_Date", nullable = false)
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
