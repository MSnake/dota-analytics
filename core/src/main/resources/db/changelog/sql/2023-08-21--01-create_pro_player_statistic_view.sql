CREATE VIEW pro_player_statistic_view
            (pro_player_id, player_name, country_code, image_id, processed_matches, win_count, win_rate, avg_match_duration,
             radiant_match_count, dire_match_count, radiant_win_count, dire_win_count, radiant_win_rate, dire_win_rate,
             avg_radiant_duration, avg_dire_duration,
             avg_apm, avg_level, sum_buyback_count, avg_buyback_count, avg_kills, kills_per_minute, avg_death, deaths_per_minute,
             avg_assists, avg_kda, avg_last_hits, avg_denies, sum_camps_stacked, avg_camps_stacked, sum_creeps_stacked,
             avg_creeps_stacked, avg_stun_duration, avg_total_xp, avg_xpm, avg_net_worth, avg_gpm, avg_hero_damage,
             avg_hero_healing, avg_tower_damage,
             sum_rune_pickups, avg_rune_pickups, sum_observer_placed, avg_observer_placed, sum_sentry_placed, avg_sentry_placed,
             sum_lane_kills, avg_lane_kills, sum_neutral_kills, avg_neutral_kills,
             sum_ancient_kills, avg_ancient_kills, sum_roshan_kills, avg_roshan_kills, sum_courier_kills,
             avg_courier_kills, sum_observer_kills, avg_observer_kills, sum_sentry_kills, avg_sentry_kills,
             sum_tower_kills, avg_tower_kills, sum_barack_kills, avg_barack_kills, sum_taked_first_blood,
             taked_first_blood_rate, sum_taked_first_roshan, taked_first_roshan_rate, sum_taked_first_tower,
             taked_first_tower_rate, sum_snitched_aegis, snitched_aegis_rate)
AS
with pro_player_off_match_info as
         (SELECT ppom.pro_player_id      as pro_player_id,
                 ppom.duration           as duration,
                 ppom.is_radiant_team    as is_radiant_team,
                 ppom.is_win             as is_win,
                 ppom.patch              as patch,
                 ppom.apm                as apm,
                 ppom.level              as level,
                 ppom.buyback_count      as buyback_count,
                 ppom.kills              as kills,
                 ppom.deaths             as death,
                 ppom.assists            as assists,
                 ppom.kda                as kda,
                 ppom.last_hits          as last_hits,
                 ppom.denies             as denies,
                 ppom.camps_stacked      as camps_stacked,
                 ppom.creeps_stacked     as creeps_stacked,
                 ppom.stun_duration      as stun_duration,
                 ppom.total_xp           as total_xp,
                 ppom.xpm                as xpm,
                 ppom.net_worth          as net_worth,
                 ppom.gpm                as gpm,
                 ppom.hero_damage        as hero_damage,
                 ppom.hero_healing       as hero_healing,
                 ppom.tower_damage       as tower_damage,
                 ppom.rune_pickups       as rune_pickups,
                 ppom.obs_placed         as obs_placed,
                 ppom.sen_placed         as sen_placed,
                 ppom.lane_kills         as lane_kills,
                 ppom.neutral_kills      as neutral_kills,
                 ppom.ancient_kills      as ancient_kills,
                 ppom.roshan_kills       as roshan_kills,
                 ppom.courier_kills      as courier_kills,
                 ppom.observer_kills     as observer_kills,
                 ppom.sentry_kills       as sentry_kills,
                 ppom.tower_kills        as tower_kills,
                 ppom.barack_kills       as barack_kills,
                 ppom.taked_first_blood  as taked_first_blood,
                 ppom.taked_first_roshan as taked_first_roshan,
                 ppom.taked_first_tower  as taked_first_tower,
                 ppom.snitched_aegis     as snitched_aegis
          FROM pro_player_official_match ppom),

     pro_player_off_match_stat as
         (SELECT ppomi.pro_player_id                                                             as pro_player_id,
                 count(pro_player_id)                                                            as processed_matches,
                 sum(case when ppomi.is_radiant_team = true then 1 else 0 end)                   as radiant_match_count,
                 sum(case when ppomi.is_radiant_team = false then 1 else 0 end)                  as dire_match_count,
                 sum(case when ppomi.is_radiant_team = true and ppomi.is_win then 1 else 0 end)  as radiant_win_count,
                 sum(case when ppomi.is_radiant_team = false and ppomi.is_win then 1 else 0 end) as dire_win_count,
                 sum(case when ppomi.is_win = true then 1 else 0 end)                            as win_count,
                 sum(case
                         when ppomi.is_radiant_team = true then ppomi.duration
                         else '00:00'::time end)                                                 as sum_radiant_duration,
                 sum(case
                         when ppomi.is_radiant_team = false then ppomi.duration
                         else '00:00'::time end)                                                 as sum_dire_duration,
                 avg(ppomi.duration)::time                                                       as avg_match_duration,
                  round(extract(epoch from sum(ppomi.duration)) / 60, 0)::integer                 as played_minutes,
                  avg(ppomi.apm)                                                                  as avg_apm,
                 avg(ppomi.level)                                                                as avg_level,
                 sum(ppomi.buyback_count)                                                        as sum_buyback_count,
                 avg(ppomi.buyback_count)                                                        as avg_buyback_count,
                 sum(ppomi.kills)                                                                as sum_kills,
                 avg(ppomi.kills)                                                                as avg_kills,
                 sum(ppomi.death)                                                                as sum_death,
                 avg(ppomi.death)                                                                as avg_death,
                 avg(ppomi.assists)                                                              as avg_assists,
                 avg(ppomi.kda)                                                                  as avg_kda,
                 avg(ppomi.last_hits)                                                            as avg_last_hits,
                 avg(ppomi.denies)                                                               as avg_denies,
                 sum(ppomi.camps_stacked)                                                        as sum_camps_stacked,
                 avg(ppomi.camps_stacked)                                                        as avg_camps_stacked,
                 sum(ppomi.creeps_stacked)                                                       as sum_creeps_stacked,
                 avg(ppomi.creeps_stacked)                                                       as avg_creeps_stacked,
                 sum(ppomi.stun_duration)                                                        as sum_stun_duration,
                 avg(ppomi.stun_duration)                                                        as avg_stun_duration,
                 avg(ppomi.total_xp)                                                             as avg_total_xp,
                 avg(ppomi.xpm)                                                                  as avg_xpm,
                 avg(ppomi.net_worth)                                                            as avg_net_worth,
                 avg(ppomi.gpm)                                                                  as avg_gpm,
                 avg(ppomi.hero_damage)                                                          as avg_hero_damage,
                 avg(ppomi.hero_healing)                                                         as avg_hero_healing,
                 avg(ppomi.tower_damage)                                                         as avg_tower_damage,
                 sum(ppomi.rune_pickups)                                                         as sum_rune_pickups,
                 avg(ppomi.rune_pickups)                                                         as avg_rune_pickups,
                 sum(ppomi.obs_placed)                                                           as sum_observer_placed,
                 avg(ppomi.obs_placed)                                                           as avg_observer_placed,
                 sum(ppomi.sen_placed)                                                           as sum_sentry_placed,
                 avg(ppomi.sen_placed)                                                           as avg_sentry_placed,
                 sum(ppomi.lane_kills)                                                           as sum_lane_kills,
                 avg(ppomi.lane_kills)                                                           as avg_lane_kills,
                 sum(ppomi.neutral_kills)                                                        as sum_neutral_kills,
                 avg(ppomi.neutral_kills)                                                        as avg_neutral_kills,
                 sum(ppomi.ancient_kills)                                                        as sum_ancient_kills,
                 avg(ppomi.ancient_kills)                                                        as avg_ancient_kills,
                 sum(ppomi.roshan_kills)                                                         as sum_roshan_kills,
                 avg(ppomi.roshan_kills)                                                         as avg_roshan_kills,
                 sum(ppomi.courier_kills)                                                        as sum_courier_kills,
                 avg(ppomi.courier_kills)                                                        as avg_courier_kills,
                 sum(ppomi.observer_kills)                                                       as sum_observer_kills,
                 avg(ppomi.observer_kills)                                                       as avg_observer_kills,
                 sum(ppomi.sentry_kills)                                                         as sum_sentry_kills,
                 avg(ppomi.sentry_kills)                                                         as avg_sentry_kills,
                 sum(ppomi.tower_kills)                                                          as sum_tower_kills,
                 avg(ppomi.tower_kills)                                                          as avg_tower_kills,
                 sum(ppomi.barack_kills)                                                         as sum_barack_kills,
                 avg(ppomi.barack_kills)                                                         as avg_barack_kills,
                 sum(case when ppomi.taked_first_blood = true then 1 else 0 end)                 as taked_first_blood_sum,
                 sum(case when ppomi.taked_first_roshan = true then 1 else 0 end)                as taked_first_roshan_sum,
                 sum(case when ppomi.taked_first_tower = true then 1 else 0 end)                 as taked_first_tower_sum,
                 sum(case when ppomi.snitched_aegis = true then 1 else 0 end)                    as snitched_aegis_sum
          FROM pro_player_off_match_info ppomi
          GROUP BY ppomi.pro_player_id)

SELECT ppoms.pro_player_id                                                               as pro_player_id,
       pp.name                                                                           as player_name,
       pp.country_code                                                                   as country_code,
       pp.image_id                                                                       as image_id,
       case when ppoms.processed_matches is null then 0 else ppoms.processed_matches end as processed_matches,
       case when ppoms.win_count is null then 0 else ppoms.win_count end                 as win_count,
       case
           when ppoms.processed_matches is null or ppoms.processed_matches = 0 then 0::numeric
           else round(ppoms.win_count::numeric / ppoms.processed_matches::numeric,
                      2) end                                                             as win_rate,
       case
           when ppoms.avg_match_duration is null then '00:00'::time
           else ppoms.avg_match_duration end                                             as avg_match_duration,

       -- radiant_side_statistic and dire_side_statistic
       case
           when ppoms.radiant_match_count is null then 0
           else ppoms.radiant_match_count end                                            as radiant_match_count,
       case
           when ppoms.dire_match_count is null then 0
           else ppoms.dire_match_count end                                               as dire_match_count,
       case
           when ppoms.radiant_win_count is null then 0
           else ppoms.radiant_win_count end                                              as radiant_win_count,
       case
           when ppoms.dire_win_count is null then 0
           else ppoms.dire_win_count end                                                 as dire_win_count,
       case
           when ppoms.radiant_win_count is null or ppoms.radiant_match_count is null or ppoms.radiant_match_count = 0
               then 0
           else round((ppoms.radiant_win_count::numeric / ppoms.radiant_match_count)::numeric,
                      2) end                                                             as radiant_win_rate,
       case
           when ppoms.dire_win_count is null or ppoms.dire_match_count is null or ppoms.dire_match_count = 0 then 0
           else round((ppoms.dire_win_count::numeric / ppoms.dire_match_count)::numeric,
                      2) end                                                             as dire_win_rate,
       case
           when ppoms.sum_radiant_duration is null or ppoms.radiant_match_count is null or ppoms.radiant_match_count = 0
               then '00:00'::time
           else (ppoms.sum_radiant_duration / ppoms.radiant_match_count)::time end       as avg_radiant_duration,
       case
           when ppoms.sum_dire_duration is null or ppoms.dire_match_count is null or ppoms.dire_match_count = 0
               then '00:00'::time
           else (ppoms.sum_dire_duration / ppoms.dire_match_count)::time end             as avg_dire_duration,

       -- pro_player_off_match_by_team_stat
       case
           when ppoms.avg_apm is null then 0
           else round(ppoms.avg_apm::numeric, 2) end                                     as avg_apm,
       case
           when ppoms.avg_level is null then 0
           else round(ppoms.avg_level::numeric, 2) end                                   as avg_level,
       case
           when ppoms.sum_buyback_count is null then 0
           else ppoms.sum_buyback_count end                                              as sum_buyback_count,
       case
           when ppoms.avg_buyback_count is null then 0
           else round(ppoms.avg_buyback_count::numeric, 2) end                           as avg_buyback_count,
       case
           when ppoms.avg_kills is null then 0
           else round(ppoms.avg_kills::numeric, 2) end                                   as avg_kills,
       case
           when ppoms.played_minutes is null or ppoms.played_minutes = 0 then 0
           when ppoms.sum_kills is null or ppoms.sum_kills = 0 then 0
           else round(ppoms.sum_kills::numeric / ppoms.played_minutes, 2) end            as kills_per_minute,
       case
           when ppoms.avg_death is null then 0
           else round(ppoms.avg_death::numeric, 2) end                                   as avg_death,
       case
           when ppoms.played_minutes is null or ppoms.played_minutes = 0 then 0
           when ppoms.sum_death is null or ppoms.sum_death = 0 then 0
           else round(ppoms.sum_death::numeric / ppoms.played_minutes, 2) end            as deaths_per_minute,
       case
           when ppoms.avg_assists is null then 0
           else round(ppoms.avg_assists::numeric, 2) end                                 as avg_assists,
       case
           when ppoms.avg_kda is null then 0
           else round(ppoms.avg_kda::numeric, 2) end                                     as avg_kda,
       case
           when ppoms.avg_last_hits is null then 0
           else round(ppoms.avg_last_hits::numeric, 2) end                               as avg_last_hits,
       case
           when ppoms.avg_denies is null then 0
           else round(ppoms.avg_denies::numeric, 2) end                                  as avg_denies,
       case
           when ppoms.sum_camps_stacked is null then 0
           else ppoms.sum_camps_stacked end                                              as sum_camps_stacked,
       round(ppoms.avg_camps_stacked::numeric, 2)                                        as avg_camps_stacked,
       case
           when ppoms.sum_creeps_stacked is null then 0
           else ppoms.sum_creeps_stacked end                                             as sum_creeps_stacked,
       case
           when ppoms.avg_creeps_stacked is null then 0
           else round(ppoms.avg_creeps_stacked::numeric, 2) end                          as avg_creeps_stacked,
       case
           when ppoms.avg_stun_duration is null then 0
           else round(ppoms.avg_stun_duration::numeric, 2) end                           as avg_stun_duration,
       case
           when ppoms.avg_total_xp is null then 0
           else round(ppoms.avg_total_xp::numeric, 2) end                                as avg_total_xp,
       case
           when ppoms.avg_xpm is null then 0
           else round(ppoms.avg_xpm::numeric, 2) end                                     as avg_xpm,
       case
           when ppoms.avg_net_worth is null then 0
           else round(ppoms.avg_net_worth::numeric, 2) end                               as avg_net_worth,
       case
           when ppoms.avg_gpm is null then 0
           else round(ppoms.avg_gpm::numeric, 2) end                                     as avg_gpm,
       case
           when ppoms.avg_hero_damage is null then 0
           else round(ppoms.avg_hero_damage::numeric, 2) end                             as avg_hero_damage,
       case
           when ppoms.avg_hero_healing is null then 0
           else round(ppoms.avg_hero_healing::numeric, 2) end                            as avg_hero_healing,
       case
           when ppoms.avg_tower_damage is null then 0
           else round(ppoms.avg_tower_damage::numeric, 2) end                            as avg_tower_damage,
       case
           when ppoms.sum_rune_pickups is null then 0
           else ppoms.sum_rune_pickups end                                               as sum_rune_pickups,
       case
           when ppoms.avg_rune_pickups is null then 0
           else round(ppoms.avg_rune_pickups::numeric, 2) end                            as avg_rune_pickups,
       case
           when ppoms.sum_observer_placed is null then 0
           else ppoms.sum_observer_placed end                                            as sum_observer_placed,
       case
           when ppoms.avg_observer_placed is null then 0
           else round(ppoms.avg_observer_placed::numeric, 2) end                         as avg_observer_placed,
       case
           when ppoms.sum_sentry_placed is null then 0
           else ppoms.sum_sentry_placed end                                              as sum_sentry_placed,
       case
           when ppoms.avg_sentry_placed is null then 0
           else round(ppoms.avg_sentry_placed::numeric, 2) end                           as avg_sentry_placed,
       case
           when ppoms.sum_lane_kills is null then 0
           else ppoms.sum_lane_kills end                                                 as sum_lane_kills,
       case
           when ppoms.avg_lane_kills is null then 0
           else round(ppoms.avg_lane_kills::numeric, 2) end                              as avg_lane_kills,
       case
           when ppoms.sum_neutral_kills is null then 0
           else ppoms.sum_neutral_kills end                                              as sum_neutral_kills,
       case
           when ppoms.avg_neutral_kills is null then 0
           else round(ppoms.avg_neutral_kills::numeric, 2) end                           as avg_neutral_kills,
       case
           when ppoms.sum_ancient_kills is null then 0
           else ppoms.sum_ancient_kills end                                              as sum_ancient_kills,
       case
           when ppoms.avg_ancient_kills is null then 0
           else round(ppoms.avg_ancient_kills::numeric, 2) end                           as avg_ancient_kills,
       case
           when ppoms.sum_roshan_kills is null then 0
           else ppoms.sum_roshan_kills end                                               as sum_roshan_kills,
       case
           when ppoms.avg_roshan_kills is null then 0
           else round(ppoms.avg_roshan_kills::numeric, 2) end                            as avg_roshan_kills,
       case
           when ppoms.sum_courier_kills is null then 0
           else ppoms.sum_courier_kills end                                              as sum_courier_kills,
       case
           when ppoms.avg_courier_kills is null then 0
           else round(ppoms.avg_courier_kills::numeric, 2) end                           as avg_courier_kills,
       case
           when ppoms.sum_observer_kills is null then 0
           else ppoms.sum_observer_kills end                                             as sum_observer_kills,
       case
           when ppoms.avg_observer_kills is null then 0
           else round(ppoms.avg_observer_kills::numeric, 2) end                          as avg_observer_kills,
       case
           when ppoms.sum_sentry_kills is null then 0
           else ppoms.sum_sentry_kills end                                               as sum_sentry_kills,
       case
           when ppoms.avg_sentry_kills is null then 0
           else round(ppoms.avg_sentry_kills::numeric, 2) end                            as avg_sentry_kills,
       case
           when ppoms.sum_tower_kills is null then 0
           else ppoms.sum_tower_kills end                                                as sum_tower_kills,
       case
           when ppoms.avg_tower_kills is null then 0
           else round(ppoms.avg_tower_kills::numeric, 2) end                             as avg_tower_kills,
       case
           when ppoms.sum_barack_kills is null then 0
           else ppoms.sum_barack_kills end                                               as sum_barack_kills,
       case
           when ppoms.avg_barack_kills is null then 0
           else round(ppoms.avg_barack_kills::numeric, 2) end                            as avg_barack_kills,
       case
           when ppoms.taked_first_blood_sum is null then 0
           else ppoms.taked_first_blood_sum end                                          as taked_first_blood_sum,
       case
           when ppoms.processed_matches is null or ppoms.processed_matches = 0 then 0::numeric
           when ppoms.taked_first_blood_sum is null then 0
           else round(ppoms.taked_first_blood_sum::numeric / ppoms.processed_matches::numeric,
                      2) end                                                             as taked_first_blood_rate,
       case
           when ppoms.taked_first_roshan_sum is null then 0
           else ppoms.taked_first_roshan_sum end                                         as taked_first_roshan_sum,
       case
           when ppoms.processed_matches is null or ppoms.processed_matches = 0 then 0::numeric
           when ppoms.taked_first_roshan_sum is null then 0
           else round(ppoms.taked_first_roshan_sum::numeric / ppoms.processed_matches::numeric,
                      2) end                                                             as taked_first_roshan_rate,
       case
           when ppoms.taked_first_tower_sum is null then 0
           else ppoms.taked_first_tower_sum end                                          as taked_first_tower_sum,
       case
           when ppoms.processed_matches is null or ppoms.processed_matches = 0 then 0::numeric
           when ppoms.taked_first_tower_sum is null then 0
           else round(ppoms.taked_first_tower_sum::numeric / ppoms.processed_matches::numeric,
                      2) end                                                             as taked_first_tower_rate,
       case
           when ppoms.snitched_aegis_sum is null then 0
           else ppoms.snitched_aegis_sum end                                             as snitched_aegis_sum,
       case
           when ppoms.processed_matches is null or ppoms.processed_matches = 0 then 0::numeric
           when ppoms.snitched_aegis_sum is null then 0
           else round(ppoms.snitched_aegis_sum::numeric / ppoms.processed_matches::numeric,
                      2) end                                                             as snitched_aegis_rate
FROM pro_player_off_match_stat ppoms
         LEFT JOIN pro_player pp on ppoms.pro_player_id = pp.id;