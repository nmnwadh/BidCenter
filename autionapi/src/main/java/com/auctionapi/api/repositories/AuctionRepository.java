package com.auctionapi.api.repositories;

import java.util.List;

 import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.auctionapi.api.entity.AuctionEntity;
 
 
@Repository
public interface  AuctionRepository extends CrudRepository<AuctionEntity,Integer> {

//	@Query(value = "select * from  hemavathy_Auctions ", nativeQuery = true)
//	Page<AuctionEntity> listallusersfromdb(Pageable pageable);
//
//	@Query(value = "SELECT count(*) from hemavathy_Auctions", nativeQuery = true)
//	String countNumberOfAuctions();

	@Query(value = "select * from  naman_users ", nativeQuery = true)
	Page<AuctionEntity> listallusersfromdb(Pageable pageable);

	@Query(value = "SELECT count(*) from naman_users", nativeQuery = true)
	String countNumberOfAuctions();


}
