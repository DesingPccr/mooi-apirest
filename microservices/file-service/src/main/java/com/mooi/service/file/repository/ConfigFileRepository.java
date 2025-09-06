package com.mooi.service.file.repository;

import com.mooi.service.file.model.ConfigFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConfigFileRepository extends JpaRepository<ConfigFile, Long> {
}
