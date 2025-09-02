package com.mooi.service.business.repository.negocio;

import com.mooi.service.business.model.business.BusinessBranchDays;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BusinessBranchDaysRepository extends JpaRepository<BusinessBranchDays, Long> {
}
