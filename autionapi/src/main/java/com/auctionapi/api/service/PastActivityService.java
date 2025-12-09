package com.auctionapi.api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.auctionapi.api.entity.PastActivityEntity;
import com.auctionapi.api.model.PastActivityIdRequest;
import com.auctionapi.api.model.PastActivityRequestBody;
import com.auctionapi.api.repositories.PastActivityRepository;

@Service
public class PastActivityService {
	@Autowired
	private  PastActivityRepository PastActivityRepository;

	

	public PastActivityEntity createAuction(PastActivityRequestBody AuctionRequestBodyObj) {

		PastActivityEntity newAuction = new PastActivityEntity();
		newAuction.setActivityId(AuctionRequestBodyObj.getActivityId());
		newAuction.setAuctionId(AuctionRequestBodyObj.getAuctionId());
		newAuction.setUserId(AuctionRequestBodyObj.getUserId());
	 
		return PastActivityRepository.save(newAuction);		 
	}

	public PastActivityEntity updateAuction(PastActivityRequestBody AuctionRequestBodyObj) {
		PastActivityEntity newAuction = new PastActivityEntity();
		newAuction.setActivityId(AuctionRequestBodyObj.getActivityId());
		newAuction.setAuctionId(AuctionRequestBodyObj.getAuctionId());
		newAuction.setUserId(AuctionRequestBodyObj.getUserId());
		newAuction.setFinalBid(AuctionRequestBodyObj.getFinalBid());
		return PastActivityRepository.save(newAuction);		 
	}

	public Page<PastActivityEntity> listpastactivity(int pageNumber, int size) {
		Pageable pageable = PageRequest.of(pageNumber, size);
		return PastActivityRepository.listpastactivity(pageable);
	}
 
	public String deleteAuction(PastActivityIdRequest fld) {
		int ActivityId= fld.getActivityId();
		PastActivityRepository.deleteById(ActivityId);
		return "Auction Deleted";
	}

	public String countNumberOfAuctions() {

		return PastActivityRepository.countNumberOfAuctions();
	}

}
