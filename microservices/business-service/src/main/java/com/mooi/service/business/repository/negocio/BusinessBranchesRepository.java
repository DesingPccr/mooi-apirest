package com.mooi.service.business.repository.negocio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mooi.service.business.model.business.BusinessBranches;

@Repository
public interface BusinessBranchesRepository extends JpaRepository<BusinessBranches, Long> {
}
