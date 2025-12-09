package com.auctionapi.api.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.auctionapi.api.entity.SavedAuctionEntity;

@Repository
public interface SavedAuctionRepository extends CrudRepository<SavedAuctionEntity,Integer> {
	@Query(value = "select * from  naman_user_saved_auctions ", nativeQuery = true)
	Page<SavedAuctionEntity> listallsavedauctions(Pageable pageable);

	@Query(value = "SELECT count(*) from naman_user_saved_auctions", nativeQuery = true)
	String countNumberOfAuctions();

}
