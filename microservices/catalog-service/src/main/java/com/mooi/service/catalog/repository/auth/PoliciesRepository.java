package com.mooi.service.catalog.repository.auth;

import com.mooi.service.catalog.dto.auth.PoliciesDto;
import com.mooi.service.catalog.model.auth.Policies;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PoliciesRepository extends JpaRepository<Policies, Long> {
    @Query("SELECT PoliciesDto(p.id, p.name, p.targetResource, p.conditionExpr, p.effect, p.status) FROM Policies p")
    List<PoliciesDto> findAllPrivate();
}
