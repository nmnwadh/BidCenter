package com.auctionapi.api.service;

 
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.stereotype.Service;

import com.auctionapi.api.entity.AuctionEntity;
import com.auctionapi.api.model.AuctionIdRequest;
import com.auctionapi.api.model.AuctionRequestBody;
import com.auctionapi.api.repositories.AuctionRepository;

@Service
public class AuctionService  {

	@Autowired
	private  AuctionRepository AuctionRepository;

	

	public AuctionEntity createAuction(AuctionRequestBody AuctionRequestBodyObj) {

		AuctionEntity newAuction = new AuctionEntity();
		newAuction.setAuctionName(AuctionRequestBodyObj.getAuctionName());
		newAuction.setAuctionId(AuctionRequestBodyObj.getParentAuctionId());
		newAuction.setCreatedAt(AuctionRequestBodyObj.getCreatedAt());
	 
		return AuctionRepository.save(newAuction);		 
	}

	public AuctionEntity updateAuction(AuctionRequestBody AuctionRequestBodyObj) {
		AuctionEntity newAuction = new AuctionEntity();
		newAuction.setAuctionId(AuctionRequestBodyObj.getAuctionId() );
		newAuction.setAuctionName(AuctionRequestBodyObj.getAuctionName());
		newAuction.setAuctionId(AuctionRequestBodyObj.getParentAuctionId());
		newAuction.setCreatedAt(AuctionRequestBodyObj.getCreatedAt());
		return AuctionRepository.save(newAuction);		 
	}

	public Page<AuctionEntity> listallusersfromdb(int pageNumber, int size) {
		Pageable pageable = PageRequest.of(pageNumber, size);
		return AuctionRepository.listallusersfromdb(pageable);
	}
 
	public String deleteAuction(AuctionIdRequest fld) {
		int AuctionId= fld.getAuctionId();
		AuctionRepository.deleteById(AuctionId);
		return "Auction Deleted";
	}

	public String countNumberOfAuctions() {

		return AuctionRepository.countNumberOfAuctions();
	}

}
