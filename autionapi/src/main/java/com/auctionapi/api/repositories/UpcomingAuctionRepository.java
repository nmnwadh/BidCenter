package com.auctionapi.api.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.auctionapi.api.entity.UpcomingAuctionEntity;

@Repository
public interface UpcomingAuctionRepository extends CrudRepository<UpcomingAuctionEntity,Integer> {
	@Query(value = "select * from  naman_upcoming_auctions ", nativeQuery = true)
	Page<UpcomingAuctionEntity> listallupcomingauctions(Pageable pageable);

	@Query(value = "SELECT count(*) from naman_upcoming_auctions", nativeQuery = true)
	String countNumberOfAuctions();

}
