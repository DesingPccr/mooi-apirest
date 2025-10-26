package com.mooi.service.rewards.repository;

import com.mooi.service.rewards.model.Rewards;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface RewardsRepository extends JpaRepository<Rewards, Long> {
}
