package com.mooi.service.business.repository.negocio;

import com.mooi.service.business.model.business.BusinessMenuBranch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BusinessMenuBranchRepository extends JpaRepository<BusinessMenuBranch, Long> {
    List<BusinessMenuBranch> findByBranchId(Long branchId);
}
