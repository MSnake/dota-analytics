package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.MatchFormat;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MatchFormatRepository extends JpaRepository<MatchFormat, String> {

    Optional<MatchFormat> findByName(@NotBlank String name);
}
