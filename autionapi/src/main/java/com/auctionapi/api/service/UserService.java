package com.auctionapi.api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.auctionapi.api.entity.UserEntity;
import com.auctionapi.api.model.UserIdRequest;
import com.auctionapi.api.model.UserRequestBody;
import com.auctionapi.api.repositories.UserRepository;

@Service
public class UserService {
	@Autowired
	private  UserRepository UserRepository;

	

	public UserEntity createAuction(UserRequestBody AuctionRequestBodyObj) {

		UserEntity newAuction = new UserEntity();
		newAuction.setUserName(AuctionRequestBodyObj.getUserName());
		newAuction.setAge(AuctionRequestBodyObj.getAge());
		newAuction.setContactNo(AuctionRequestBodyObj.getContactNo());
	 
		return UserRepository.save(newAuction);		 
	}

	public UserEntity updateAuction(UserRequestBody AuctionRequestBodyObj) {
		UserEntity newAuction = new UserEntity();
		newAuction.setUserId(AuctionRequestBodyObj.getUserId() );
		newAuction.setUserName(AuctionRequestBodyObj.getUserName());
		newAuction.setAge(AuctionRequestBodyObj.getAge());
		newAuction.setContactNo(AuctionRequestBodyObj.getContactNo());
		return UserRepository.save(newAuction);		 
	}

	public Page<UserEntity> listallusersfromdb(int pageNumber, int size) {
		Pageable pageable = PageRequest.of(pageNumber, size);
		return UserRepository.listallusersfromdb(pageable);
	}
 
	public String deleteAuction(UserIdRequest fld) {
		int AuctionId= fld.getAuctionId();
		UserRepository.deleteById(AuctionId);
		return "Auction Deleted";
	}

	public String countNumberOfAuctions() {

		return UserRepository.countNumberOfAuctions();
	}

}
