package com.mooi.service.experiences.repository;

import com.mooi.service.experiences.model.Experience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExperiencesRepository  extends JpaRepository<Experience, Long> {
}
