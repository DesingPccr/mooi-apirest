package com.mooi.service.promotions.repository;


import com.mooi.service.promotions.model.Promotions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;

@Repository
public interface PromotionsRepository extends JpaRepository<Promotions, BigInteger> {
}
