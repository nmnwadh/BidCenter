package com.auctionapi.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.auctionapi.api.model.AuctionIdRequest;
import com.auctionapi.api.model.UserIdRequest;
import com.auctionapi.api.model.AuctionRequestBody;
import com.auctionapi.api.model.UserRequestBody;
import com.auctionapi.api.service.AuctionService;
import com.auctionapi.api.service.UserService;

@RestController
@CrossOrigin
public class UserController {
	@Autowired
	private  AuctionService AuctionService;
	@Autowired
	private UserService UserService;
//	@RequestMapping(value = "/createAuction", method = RequestMethod.POST)
//	public ResponseEntity<?> createAuction(@RequestBody AuctionRequestBody AuctionReqBody) throws Exception {
//		return ResponseEntity.ok(AuctionService.createAuction(AuctionReqBody));
//	}
//	
//	@RequestMapping(value = "/updateAuction", method = RequestMethod.PUT)
//	public ResponseEntity<?> updateAuction(@RequestBody AuctionRequestBody AuctionReqBody) throws Exception {
//		return ResponseEntity.ok(AuctionService.updateAuction(AuctionReqBody));
//	}		
//	
	@RequestMapping(value = "/list-all-users", method = RequestMethod.GET)
	public ResponseEntity<?> listAllUsers(@RequestParam(defaultValue = "0") final Integer pageNumber,
			@RequestParam(defaultValue = "10") final Integer size) throws Exception {
		return ResponseEntity.ok(UserService.listallusersfromdb(pageNumber, size));
	}		
//	
//	@RequestMapping(value = "/deleteAuction", method = RequestMethod.DELETE)
//	public ResponseEntity<?> deleteAuction(@RequestBody AuctionIdRequest user) throws Exception {
//		return ResponseEntity.ok(AuctionService.deleteAuction(user));
//	}		
//	
//	@RequestMapping(value = "/Auctionscount", method = RequestMethod.GET)
//	public ResponseEntity<?> countNumberOfAuctions() throws Exception {
//		return ResponseEntity.ok((AuctionService.countNumberOfAuctions()));
//	}

}
