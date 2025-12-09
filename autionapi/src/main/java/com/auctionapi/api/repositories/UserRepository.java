package com.auctionapi.api.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.auctionapi.api.entity.UserEntity;

@Repository
public interface UserRepository extends CrudRepository<UserEntity,Integer> {
	@Query(value = "select * from  naman_users ", nativeQuery = true)
	Page<UserEntity> listallusersfromdb(Pageable pageable);

	@Query(value = "SELECT count(*) from naman_users", nativeQuery = true)
	String countNumberOfAuctions();

}
