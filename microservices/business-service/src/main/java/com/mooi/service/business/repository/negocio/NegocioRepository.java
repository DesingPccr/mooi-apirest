package com.mooi.service.business.repository.negocio;

import com.mooi.service.business.model.business.Businesses;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NegocioRepository extends JpaRepository<Businesses, Long> {
}
