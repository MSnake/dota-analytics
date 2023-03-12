package com.analytics.dota.db.dao;

import com.analytics.dota.db.model.Item;
import com.analytics.dota.db.model.ProTeam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ItemRepository extends JpaRepository<Item, String> {

    Optional<Item> findByItemId(Integer itemId);

    @Query("select case when count(i)> 0 then true else false end from Item i where i.itemId = :itemId")
    boolean existsItemByItemId(@Param("itemId") Integer itemId);
}
