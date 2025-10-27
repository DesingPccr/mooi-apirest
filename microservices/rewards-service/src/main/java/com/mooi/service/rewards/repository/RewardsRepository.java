package com.mooi.service.rewards.repository;

import com.mooi.service.rewards.model.Rewards;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface RewardsRepository extends JpaRepository<Rewards, Long> {
}
