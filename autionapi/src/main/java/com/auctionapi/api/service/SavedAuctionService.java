package com.auctionapi.api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.auctionapi.api.entity.SavedAuctionEntity;
import com.auctionapi.api.model.SavedAuctionIdRequest;
import com.auctionapi.api.model.SavedAuctionRequestBody;
import com.auctionapi.api.repositories.SavedAuctionRepository;

@Service
public class SavedAuctionService {
	@Autowired
	private  SavedAuctionRepository SavedAuctionRepository;

	

	public SavedAuctionEntity createAuction(SavedAuctionRequestBody AuctionRequestBodyObj) {

		SavedAuctionEntity newAuction = new SavedAuctionEntity();
		newAuction.setSavedId(AuctionRequestBodyObj.getSavedId());
		newAuction.setAuctionId(AuctionRequestBodyObj.getAuctionId());
		newAuction.setProductName(AuctionRequestBodyObj.getProductName());
	 
		return SavedAuctionRepository.save(newAuction);		 
	}

	public SavedAuctionEntity updateAuction(SavedAuctionRequestBody AuctionRequestBodyObj) {
		SavedAuctionEntity newAuction = new SavedAuctionEntity();
		newAuction.setSavedId(AuctionRequestBodyObj.getSavedId());
		newAuction.setAuctionId(AuctionRequestBodyObj.getAuctionId());
		newAuction.setProductName(AuctionRequestBodyObj.getProductName());
		newAuction.setStatus(AuctionRequestBodyObj.getStatus());
		return SavedAuctionRepository.save(newAuction);		 
	}

	public Page<SavedAuctionEntity> listallsavedauctions(int pageNumber, int size) {
		Pageable pageable = PageRequest.of(pageNumber, size);
		return SavedAuctionRepository.listallsavedauctions(pageable);
	}
 
	public String deleteAuction(SavedAuctionIdRequest fld) {
		int SavedId= fld.getSavedId();
		SavedAuctionRepository.deleteById(SavedId);
		return "Auction Deleted";
	}

	public String countNumberOfAuctions() {

		return SavedAuctionRepository.countNumberOfAuctions();
	}

}
