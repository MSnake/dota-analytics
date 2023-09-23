package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.Hero;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface HeroRepository extends JpaRepository<Hero, String> {

    Optional<Hero> findByHeroId(@NotNull Integer heroId);

    @Query("select case when count(h)> 0 then true else false end from Hero h where h.heroId = :heroId")
    boolean existsHeroByHeroId(@Param("heroId") Integer heroId);
}
