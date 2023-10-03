package com.analytics.dota.db.dao.auth;

import com.analytics.dota.db.model.auth.AuthApiKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthApiKeyRepository extends JpaRepository<AuthApiKey, String> {

    @Query("select case when count(h)> 0 then true else false end from AuthApiKey h where h.id = :apiKey and h.expireDate >= CURRENT_DATE")
    boolean isAliveApiKey(@Param("apiKey") String apiKey);
}
