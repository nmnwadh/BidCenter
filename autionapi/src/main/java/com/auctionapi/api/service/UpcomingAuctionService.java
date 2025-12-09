package com.auctionapi.api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.auctionapi.api.entity.UpcomingAuctionEntity;
import com.auctionapi.api.model.UpcomingAuctionIdRequest;
import com.auctionapi.api.model.UpcomingAuctionRequestBody;
import com.auctionapi.api.repositories.UpcomingAuctionRepository;

@Service
public class UpcomingAuctionService {
	@Autowired
	private  UpcomingAuctionRepository UpcomingAuctionRepository;

	

	public UpcomingAuctionEntity createAuction(UpcomingAuctionRequestBody AuctionRequestBodyObj) {

		UpcomingAuctionEntity newAuction = new UpcomingAuctionEntity();
		newAuction.setUpcomingId(AuctionRequestBodyObj.getUpcomingId());
		newAuction.setAuctionId(AuctionRequestBodyObj.getAuctionId());
		newAuction.setProductName(AuctionRequestBodyObj.getProductName());
	 
		return UpcomingAuctionRepository.save(newAuction);		 
	}

	public UpcomingAuctionEntity updateAuction(UpcomingAuctionRequestBody AuctionRequestBodyObj) {
		UpcomingAuctionEntity newAuction = new UpcomingAuctionEntity();
		newAuction.setUpcomingId(AuctionRequestBodyObj.getUpcomingId());
		newAuction.setAuctionId(AuctionRequestBodyObj.getAuctionId());
		newAuction.setProductName(AuctionRequestBodyObj.getProductName());
		newAuction.setOpeningBit(AuctionRequestBodyObj.getOpeningBit());
		return UpcomingAuctionRepository.save(newAuction);		 
	}

	public Page<UpcomingAuctionEntity> listallupcomingauctions(int pageNumber, int size) {
		Pageable pageable = PageRequest.of(pageNumber, size);
		return UpcomingAuctionRepository.listallupcomingauctions(pageable);
	}
 
	public String deleteAuction(UpcomingAuctionIdRequest fld) {
		int UpcomingId= fld.getUpcomingId();
		UpcomingAuctionRepository.deleteById(UpcomingId);
		return "Auction Deleted";
	}

	public String countNumberOfAuctions() {

		return UpcomingAuctionRepository.countNumberOfAuctions();
	}

}
