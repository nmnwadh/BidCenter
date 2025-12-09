package com.auctionapi.api.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.auctionapi.api.entity.PastActivityEntity;

@Repository
public interface PastActivityRepository extends CrudRepository<PastActivityEntity,Integer> {
	@Query(value = "select * from  naman_user_past_activity ", nativeQuery = true)
	Page<PastActivityEntity> listpastactivity(Pageable pageable);

	@Query(value = "SELECT count(*) from naman_user_past_activity", nativeQuery = true)
	String countNumberOfAuctions();

}
