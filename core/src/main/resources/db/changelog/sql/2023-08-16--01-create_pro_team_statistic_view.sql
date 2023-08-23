CREATE VIEW pro_team_statistic_view
            (pro_team_id, name, tag, rating, all_win_rate, all_win, all_losses,
             processed_matches,
             radiant_match_count, dire_match_count, radiant_win_count, dire_win_count, current_radiant_win_rate,
             current_dire_win_rate, current_win_rate, avg_radiant_first_blood_time, avg_dire_first_blood_time,
             avg_first_blood_time, avg_radiant_duration, avg_dire_duration,
             avg_duration, avg_apm, avg_level, sum_buyback_count, avg_buyback_count, avg_kills, kills_per_minute,
             avg_death, avg_assists, avg_kda, avg_last_hits, avg_denies, sum_camps_stacked, avg_camps_stacked,
             sum_creeps_stacked,
             avg_creeps_stacked, avg_stun_duration, avg_total_xp, avg_xpm, avg_net_worth, avg_gpm, avg_hero_damage,
             avg_hero_healing, avg_tower_damage, sum_rune_pickups, avg_rune_pickups, sum_observer_placed,
             avg_observer_placed,
             sum_sentry_placed, avg_sentry_placed, sum_lane_kills, avg_lane_kills, sum_neutral_kills, avg_neutral_kills,
             sum_ancient_kills, avg_ancient_kills, sum_roshan_kills, avg_roshan_kills, sum_courier_kills,
             avg_courier_kills, sum_observer_kills, avg_observer_kills, sum_sentry_kills, avg_sentry_kills,
             sum_tower_kills, avg_tower_kills, sum_barack_kills, avg_barack_kills, sum_taked_first_blood,
             taked_first_blood_rate, sum_taked_first_roshan, taked_first_roshan_rate, sum_taked_first_tower,
             taked_first_tower_rate, sum_snitched_aegis, snitched_aegis_rate)
AS
with main_pro_team_stat as
         (SELECT pt.id::character varying(36)                                                    as id,
                 pt.name::character varying(36)                                                  as name,
                 pt.tag                                                                          as tag,
                 pt.rating                                                                       as rating,
                 round((pt.wins::numeric / (pt.wins::numeric + pt.losses::numeric))::numeric, 2) as all_win_rate,
                 pt.wins                                                                         as all_wins,
                 pt.losses                                                                       as all_losses
          FROM pro_team pt
          WHERE pt.wins + pt.losses > 0),

     radiant_pro_team_stat as
         (SELECT ptom.radiant_team_id                                        as team_id,
                 count(*)                                                    as processed,
                 sum(case when ptom.is_radiant_win = true then 1 else 0 end) as radiant_win_count,
                 avg(ptom.first_blood_time)::time                            as avg_fist_blood_time,
                 sum(ptom.first_blood_time)::time                            as sum_fist_blood_time,
                 avg(duration)::time                                         as avg_duration,
                 sum(duration)::time                                         as sum_duration
          FROM pro_team_official_match ptom
          GROUP BY ptom.radiant_team_id),

     dire_pro_team_stat as
         (SELECT ptom.dire_team_id                                            as team_id,
                 count(*)                                                     as processed,
                 sum(case when ptom.is_radiant_win = false then 1 else 0 end) as dire_win_count,
                 avg(ptom.first_blood_time)::time                             as avg_fist_blood_time,
                 sum(ptom.first_blood_time)::time                             as sum_fist_blood_time,
                 avg(duration)::time                                          as avg_duration,
                 sum(duration)::time                                          as sum_duration
          FROM pro_team_official_match ptom
          GROUP BY ptom.dire_team_id),

     pro_player_off_match_by_team as
         (SELECT case when ppom.is_radiant_team = true then ptom.radiant_team_id else ptom.dire_team_id end as team_id,
                 ppom.match_id                                                                              as match_id,
                 ppom.pro_team_official_match_id                                                            as pro_team_official_match_id,
                 ppom.pro_player_id                                                                         as pro_player_id,
                 ppom.hero_id                                                                               as hero_id,
                 ppom.duration                                                                              as duration,
                 ppom.is_radiant_team                                                                       as is_radiant_team,
                 ppom.is_win                                                                                as is_win,
                 ppom.patch                                                                                 as patch,
                 ppom.apm                                                                                   as apm,
                 ppom.level                                                                                 as level,
                 ppom.buyback_count                                                                         as buyback_count,
                 ppom.kills                                                                                 as kills,
                 ppom.deaths                                                                                as death,
                 ppom.assists                                                                               as assists,
                 ppom.kda                                                                                   as kda,
                 ppom.last_hits                                                                             as last_hits,
                 ppom.denies                                                                                as denies,
                 ppom.camps_stacked                                                                         as camps_stacked,
                 ppom.creeps_stacked                                                                        as creeps_stacked,
                 ppom.stun_duration                                                                         as stun_duration,
                 ppom.total_xp                                                                              as total_xp,
                 ppom.xpm                                                                                   as xpm,
                 ppom.net_worth                                                                             as net_worth,
                 ppom.gpm                                                                                   as gpm,
                 ppom.hero_damage                                                                           as hero_damage,
                 ppom.hero_healing                                                                          as hero_healing,
                 ppom.tower_damage                                                                          as tower_damage,
                 ppom.rune_pickups                                                                          as rune_pickups,
                 ppom.obs_placed                                                                            as obs_placed,
                 ppom.sen_placed                                                                            as sen_placed,
                 ppom.lane_kills                                                                            as lane_kills,
                 ppom.neutral_kills                                                                         as neutral_kills,
                 ppom.ancient_kills                                                                         as ancient_kills,
                 ppom.roshan_kills                                                                          as roshan_kills,
                 ppom.courier_kills                                                                         as courier_kills,
                 ppom.observer_kills                                                                        as observer_kills,
                 ppom.sentry_kills                                                                          as sentry_kills,
                 ppom.tower_kills                                                                           as tower_kills,
                 ppom.barack_kills                                                                          as barack_kills,
                 ppom.taked_first_blood                                                                     as taked_first_blood,
                 ppom.taked_first_roshan                                                                    as taked_first_roshan,
                 ppom.taked_first_tower                                                                     as taked_first_tower,
                 ppom.snitched_aegis                                                                        as snitched_aegis
          FROM pro_player_official_match ppom
                   LEFT JOIN pro_team_official_match ptom on ppom.pro_team_official_match_id = ptom.id),

     pro_player_off_match_by_team_and_match as
         (SELECT ppombt.team_id                                                        as team_id,
                 ppombt.match_id                                                       as match_id,
                 count(team_id) / 5                                                    as processed,
                 sum(ppombt.apm)                                                       as sum_apm,
                 avg(ppombt.apm)                                                       as avg_apm,
                 avg(ppombt.duration)::time                                            as avg_duration,
                 sum(ppombt.level)                                                     as sum_level,
                 avg(ppombt.level)                                                     as avg_level,
                 sum(ppombt.buyback_count)                                             as sum_buyback_count,
                 sum(ppombt.kills)                                                     as sum_kills,
                 avg(ppombt.kills)                                                     as avg_kills,
                 sum(ppombt.death)                                                     as sum_death,
                 avg(ppombt.death)                                                     as avg_death,
                 sum(ppombt.assists)                                                   as sum_assists,
                 avg(ppombt.assists)                                                   as avg_assists,
                 sum(ppombt.kda)                                                       as sum_kda,
                 avg(ppombt.kda)                                                       as avg_kda,
                 sum(ppombt.last_hits)                                                 as sum_last_hits,
                 avg(ppombt.last_hits)                                                 as avg_last_hits,
                 sum(ppombt.denies)                                                    as sum_denies,
                 avg(ppombt.denies)                                                    as avg_denies,
                 sum(ppombt.camps_stacked)                                             as sum_camps_stacked,
                 sum(ppombt.creeps_stacked)                                            as sum_creeps_stacked,
                 sum(ppombt.stun_duration)                                             as sum_stun_duration,
                 avg(ppombt.stun_duration)                                             as avg_stun_duration,
                 sum(ppombt.total_xp)                                                  as sum_total_xp,
                 avg(ppombt.total_xp)                                                  as avg_total_xp,
                 sum(ppombt.xpm)                                                       as sum_xpm,
                 avg(ppombt.xpm)                                                       as avg_xpm,
                 sum(ppombt.net_worth)                                                 as sum_net_worth,
                 avg(ppombt.net_worth)                                                 as avg_net_worth,
                 sum(ppombt.gpm)                                                       as sum_gpm,
                 avg(ppombt.gpm)                                                       as avg_gpm,
                 sum(ppombt.hero_damage)                                               as sum_hero_damage,
                 avg(ppombt.hero_damage)                                               as avg_hero_damage,
                 sum(ppombt.hero_healing)                                              as sum_hero_healing,
                 avg(ppombt.hero_healing)                                              as avg_hero_healing,
                 sum(ppombt.tower_damage)                                              as sum_tower_damage,
                 avg(ppombt.tower_damage)                                              as avg_tower_damage,
                 sum(ppombt.rune_pickups)                                              as sum_rune_pickups,
                 sum(ppombt.obs_placed)                                                as sum_observer_placed,
                 sum(ppombt.sen_placed)                                                as sum_sentry_placed,
                 sum(ppombt.lane_kills)                                                as sum_lane_kills,
                 sum(ppombt.neutral_kills)                                             as sum_neutral_kills,
                 sum(ppombt.ancient_kills)                                             as sum_ancient_kills,
                 sum(ppombt.roshan_kills)                                              as sum_roshan_kills,
                 sum(ppombt.courier_kills)                                             as sum_courier_kills,
                 sum(ppombt.observer_kills)                                            as sum_observer_kills,
                 sum(ppombt.sentry_kills)                                              as sum_sentry_kills,
                 sum(ppombt.tower_kills)                                               as sum_tower_kills,
                 sum(ppombt.barack_kills)                                              as sum_barack_kills,
                 sum(case when ppombt.taked_first_blood = true then 1 else 0 end)      as taked_first_blood_sum,
                 sum(case when ppombt.taked_first_roshan = true then 1 else 0 end) / 5 as taked_first_roshan_sum,
                 sum(case when ppombt.taked_first_tower = true then 1 else 0 end)      as taked_first_tower_sum,
                 sum(case when ppombt.snitched_aegis = true then 1 else 0 end)         as snitched_aegis_sum
          FROM pro_player_off_match_by_team ppombt
          GROUP BY ppombt.team_id, ppombt.match_id),


     pro_player_off_match_by_team_stat as
         (SELECT ppombt.team_id                                                       as team_id,
                 sum(ppombt.processed)                                                as processed,
                 sum(ppombt.sum_apm)                                                  as sum_apm,
                 avg(ppombt.avg_apm)                                                  as avg_apm,
                 avg(ppombt.avg_duration)::time                                       as avg_duration,
                 round(extract(epoch from sum(ppombt.avg_duration)) / 60, 0)::integer as played_minutes,
                 sum(ppombt.sum_level)                                                as sum_level,
                 avg(ppombt.avg_level)                                                as avg_level,
                 sum(ppombt.sum_buyback_count)                                        as sum_buyback_count,
                 sum(ppombt.sum_kills)                                                as sum_kills,
                 avg(ppombt.avg_kills)                                                as avg_kills,
                 sum(ppombt.sum_death)                                                as sum_death,
                 avg(ppombt.avg_death)                                                as avg_death,
                 sum(ppombt.sum_assists)                                              as sum_assists,
                 avg(ppombt.avg_assists)                                              as avg_assists,
                 sum(ppombt.sum_kda)                                                  as sum_kda,
                 avg(ppombt.avg_kda)                                                  as avg_kda,
                 sum(ppombt.sum_last_hits)                                            as sum_last_hits,
                 avg(ppombt.avg_last_hits)                                            as avg_last_hits,
                 sum(ppombt.sum_denies)                                               as sum_denies,
                 avg(ppombt.avg_denies)                                               as avg_denies,
                 sum(ppombt.sum_camps_stacked)                                        as sum_camps_stacked,
                 sum(ppombt.sum_creeps_stacked)                                       as sum_creeps_stacked,
                 sum(ppombt.sum_stun_duration)                                        as sum_stun_duration,
                 avg(ppombt.avg_stun_duration)                                        as avg_stun_duration,
                 sum(ppombt.sum_total_xp)                                             as sum_total_xp,
                 avg(ppombt.avg_total_xp)                                             as avg_total_xp,
                 sum(ppombt.sum_xpm)                                                  as sum_xpm,
                 avg(ppombt.avg_xpm)                                                  as avg_xpm,
                 sum(ppombt.sum_net_worth)                                            as sum_net_worth,
                 avg(ppombt.avg_net_worth)                                            as avg_net_worth,
                 sum(ppombt.sum_gpm)                                                  as sum_gpm,
                 avg(ppombt.avg_gpm)                                                  as avg_gpm,
                 sum(ppombt.sum_hero_damage)                                          as sum_hero_damage,
                 avg(ppombt.avg_hero_damage)                                          as avg_hero_damage,
                 sum(ppombt.sum_hero_healing)                                         as sum_hero_healing,
                 avg(ppombt.avg_hero_healing)                                         as avg_hero_healing,
                 sum(ppombt.sum_tower_damage)                                         as sum_tower_damage,
                 avg(ppombt.avg_tower_damage)                                         as avg_tower_damage,
                 sum(ppombt.sum_rune_pickups)                                         as sum_rune_pickups,
                 sum(ppombt.sum_observer_placed)                                      as sum_observer_placed,
                 sum(ppombt.sum_sentry_placed)                                        as sum_sentry_placed,
                 sum(ppombt.sum_lane_kills)                                           as sum_lane_kills,
                 sum(ppombt.sum_neutral_kills)                                        as sum_neutral_kills,
                 sum(ppombt.sum_ancient_kills)                                        as sum_ancient_kills,
                 sum(ppombt.sum_roshan_kills)                                         as sum_roshan_kills,
                 sum(ppombt.sum_courier_kills)                                        as sum_courier_kills,
                 sum(ppombt.sum_observer_kills)                                       as sum_observer_kills,
                 sum(ppombt.sum_sentry_kills)                                         as sum_sentry_kills,
                 sum(ppombt.sum_tower_kills)                                          as sum_tower_kills,
                 sum(ppombt.sum_barack_kills)                                         as sum_barack_kills,
                 sum(case when ppombt.taked_first_blood_sum > 0 then 1 else 0 end)    as taked_first_blood_sum,
                 sum(case when ppombt.taked_first_roshan_sum > 0 then 1 else 0 end)   as taked_first_roshan_sum,
                 sum(case when ppombt.taked_first_tower_sum > 0 then 1 else 0 end)    as taked_first_tower_sum,
                 sum(case when ppombt.taked_first_tower_sum > 0 then 1 else 0 end)    as snitched_aegis_sum
          FROM pro_player_off_match_by_team_and_match ppombt
          GROUP BY ppombt.team_id)

SELECT mpts.id                                                                            as team_id,
       mpts.name                                                                          as name,
       mpts.tag                                                                           as tag,
       mpts.rating                                                                        as rating,
       mpts.all_win_rate                                                                  as all_win_rate,
       mpts.all_wins                                                                      as all_wins,
       mpts.all_losses                                                                    as all_losses,

       -- radiant_pro_team_stat and dire_pro_team_stat
       case when ppombts.processed is null then 0 else ppombts.processed end              as processed_matches,
       case when rpts.processed is null then 0 else rpts.processed end                    as radiant_match_processed,
       case when dpts.processed is null then 0 else dpts.processed end                    as dire_match_processed,
       case
           when rpts.radiant_win_count is null then 0
           else rpts.radiant_win_count end                                                as radiant_win_count,
       case
           when dpts.dire_win_count is null then 0
           else dpts.dire_win_count end                                                   as dire_win_count,
       case
           when rpts.radiant_win_count is null or rpts.processed is null or rpts.processed = 0 then 0
           else round((rpts.radiant_win_count::numeric / rpts.processed)::numeric,
                      2) end                                                              as current_radiant_win_rate,
       case
           when dpts.dire_win_count is null or dpts.processed is null or dpts.processed = 0 then 0
           else round((dpts.dire_win_count::numeric / dpts.processed)::numeric, 2) end    as current_dire_win_rate,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when dpts.dire_win_count is null and rpts.radiant_win_count is null then 0
           when rpts.radiant_win_count is null and dpts.dire_win_count is not null then round(
                   (dpts.dire_win_count::numeric / ppombts.processed)::numeric, 2)
           when dpts.dire_win_count is null and rpts.radiant_win_count is not null then round(
                   (rpts.radiant_win_count::numeric / ppombts.processed)::numeric, 2)
           else round(((rpts.radiant_win_count + dpts.dire_win_count)::numeric / ppombts.processed)::numeric,
                      2) end                                                              as current_win_rate,
       case
           when rpts.avg_fist_blood_time is null then '00:00'::time
           else rpts.avg_fist_blood_time end                                              as avg_radiant_fist_blood_time,
       case
           when dpts.avg_fist_blood_time is null then '00:00'::time
           else dpts.avg_fist_blood_time end                                              as avg_dire_fist_blood_time,
       case
           when rpts.avg_fist_blood_time is null and dpts.avg_fist_blood_time is null then '00:00'::time
           when rpts.avg_fist_blood_time is null and dpts.avg_fist_blood_time is not null then dpts.avg_fist_blood_time::time
           when dpts.avg_fist_blood_time is null and rpts.avg_fist_blood_time is not null then rpts.avg_fist_blood_time::time
           else ((dpts.avg_fist_blood_time::time + rpts.avg_fist_blood_time::interval) /
                 2)::time end                                                             as avg_fist_blood_time,
       case
           when rpts.avg_duration is null then '00:00'::time
           else rpts.avg_duration end                                                     as avg_radiant_duration,
       case
           when dpts.avg_duration is null then '00:00'::time
           else dpts.avg_duration end                                                     as avg_dire_duration,

       -- pro_player_off_match_by_team_stat
       case
           when ppombts.avg_duration is null then '00:00'::time
           else ppombts.avg_duration end                                                  as avg_duration,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_apm is null then 0
           else round(ppombts.sum_apm::numeric / ppombts.processed, 2) end                as avg_apm,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_level is null then 0
           else round(ppombts.sum_level::numeric / ppombts.processed, 2) end              as avg_level,
       case
           when ppombts.sum_buyback_count is null then 0
           else ppombts.sum_buyback_count end                                             as sum_buyback_count,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_buyback_count is null then 0
           else round(ppombts.sum_buyback_count::numeric / ppombts.processed, 2) end      as avg_buyback_count,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_kills is null then 0
           else round(ppombts.sum_kills::numeric / ppombts.processed, 2) end              as avg_kills,
       case
           when ppombts.played_minutes is null or ppombts.played_minutes = 0 then 0
           when ppombts.sum_kills is null then 0
           else round(ppombts.sum_kills::numeric / ppombts.played_minutes, 2) end         as kills_per_minute,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_death is null then 0
           else round(ppombts.sum_death::numeric / ppombts.processed, 2) end              as avg_death,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_assists is null then 0
           else round(ppombts.sum_assists::numeric / ppombts.processed, 2) end            as avg_assists,

       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_kda is null then 0
           else round(ppombts.sum_kda::numeric / ppombts.processed, 2) end                as avg_kda,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_last_hits is null then 0
           else round(ppombts.sum_last_hits::numeric / ppombts.processed, 2) end          as avg_last_hits,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_denies is null then 0
           else round(ppombts.sum_denies::numeric / ppombts.processed, 2) end             as avg_denies,
       case
           when ppombts.sum_camps_stacked is null then 0
           else ppombts.sum_camps_stacked end                                             as sum_camps_stacked,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_camps_stacked is null then 0
           else round(ppombts.sum_camps_stacked::numeric / ppombts.processed, 2) end      as avg_camps_stacked,
       case
           when ppombts.sum_creeps_stacked is null then 0
           else ppombts.sum_creeps_stacked end                                            as sum_creeps_stacked,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_creeps_stacked is null then 0
           else round(ppombts.sum_creeps_stacked::numeric / ppombts.processed, 2) end     as avg_creeps_stacked,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_stun_duration is null then 0
           else round(ppombts.sum_stun_duration::numeric / ppombts.processed, 2) end      as avg_stun_duration,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_total_xp is null then 0
           else round(ppombts.sum_total_xp::numeric / ppombts.processed, 2) end           as avg_total_xp,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_xpm is null then 0
           else round(ppombts.sum_xpm::numeric / ppombts.processed, 2) end                as avg_xpm,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_net_worth is null then 0
           else round(ppombts.sum_net_worth::numeric / ppombts.processed, 2) end          as avg_net_worth,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_gpm is null then 0
           else round(ppombts.sum_gpm::numeric / ppombts.processed, 2) end                as avg_gpm,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_hero_damage is null then 0
           else round(ppombts.sum_hero_damage::numeric / ppombts.processed, 2) end        as avg_hero_damage,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_hero_healing is null then 0
           else round(ppombts.sum_hero_healing::numeric / ppombts.processed, 2) end       as avg_hero_healing,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_tower_damage is null then 0
           else round(ppombts.sum_tower_damage::numeric / ppombts.processed, 2) end       as avg_tower_damage,
       case
           when ppombts.sum_rune_pickups is null then 0
           else ppombts.sum_rune_pickups end                                              as sum_rune_pickups,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_rune_pickups is null then 0
           else round(ppombts.sum_rune_pickups::numeric / ppombts.processed, 2) end       as avg_rune_pickups,
       case
           when ppombts.sum_observer_placed is null then 0
           else ppombts.sum_observer_placed end                                           as sum_observer_placed,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_observer_placed is null then 0
           else round(ppombts.sum_observer_placed::numeric / ppombts.processed, 2) end    as avg_observer_placed,
       case
           when ppombts.sum_sentry_placed is null then 0
           else ppombts.sum_sentry_placed end                                             as sum_sentry_placed,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_sentry_placed is null then 0
           else round(ppombts.sum_sentry_placed::numeric / ppombts.processed, 2) end      as avg_sentry_placed,
       case
           when ppombts.sum_lane_kills is null then 0
           else ppombts.sum_lane_kills end                                                as sum_lane_kills,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_lane_kills is null then 0
           else round(ppombts.sum_lane_kills::numeric / ppombts.processed, 2) end         as avg_lane_kills,
       case
           when ppombts.sum_neutral_kills is null then 0
           else ppombts.sum_neutral_kills end                                             as sum_neutral_kills,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_neutral_kills is null then 0
           else round(ppombts.sum_neutral_kills::numeric / ppombts.processed, 2) end      as avg_neutral_kills,
       case
           when ppombts.sum_ancient_kills is null then 0
           else ppombts.sum_ancient_kills end                                             as sum_ancient_kills,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_ancient_kills is null then 0
           else round(ppombts.sum_ancient_kills::numeric / ppombts.processed, 2) end      as avg_ancient_kills,
       case
           when ppombts.sum_roshan_kills is null then 0
           else ppombts.sum_roshan_kills end                                              as sum_roshan_kills,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_roshan_kills is null then 0
           else round(ppombts.sum_roshan_kills::numeric / ppombts.processed, 2) end       as avg_roshan_kills,
       case
           when ppombts.sum_courier_kills is null then 0
           else ppombts.sum_courier_kills end                                             as sum_courier_kills,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_courier_kills is null then 0
           else round(ppombts.sum_courier_kills::numeric / ppombts.processed, 2) end      as avg_courier_kills,
       case
           when ppombts.sum_observer_kills is null then 0
           else ppombts.sum_observer_kills end                                            as sum_observer_kills,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_observer_kills is null then 0
           else round(ppombts.sum_observer_kills::numeric / ppombts.processed, 2) end     as avg_observer_kills,
       case
           when ppombts.sum_sentry_kills is null then 0
           else ppombts.sum_sentry_kills end                                              as sum_sentry_kills,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_sentry_kills is null then 0
           else round(ppombts.sum_sentry_kills::numeric / ppombts.processed, 2) end       as avg_sentry_kills,
       case
           when ppombts.sum_tower_kills is null then 0
           else ppombts.sum_tower_kills end                                               as sum_tower_kills,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_tower_kills is null then 0
           else round(ppombts.sum_tower_kills::numeric / ppombts.processed, 2) end        as avg_tower_kills,
       case
           when ppombts.sum_barack_kills is null then 0
           else ppombts.sum_barack_kills end                                              as sum_barack_kills,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.sum_barack_kills is null then 0
           else round(ppombts.sum_barack_kills::numeric / ppombts.processed, 2) end       as avg_barack_kills,
       case
           when ppombts.taked_first_blood_sum is null then 0
           else ppombts.taked_first_blood_sum end                                         as taked_first_blood_sum,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.taked_first_blood_sum is null then 0
           else round(ppombts.taked_first_blood_sum::numeric / ppombts.processed, 2) end  as taked_first_blood_rate,
       case
           when ppombts.taked_first_roshan_sum is null then 0
           else ppombts.taked_first_roshan_sum end                                        as taked_first_roshan_sum,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.taked_first_roshan_sum is null then 0
           else round(ppombts.taked_first_roshan_sum::numeric / ppombts.processed, 2) end as taked_first_roshan_rate,
       case
           when ppombts.taked_first_tower_sum is null then 0
           else ppombts.taked_first_tower_sum end                                         as taked_first_tower_sum,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.taked_first_tower_sum is null then 0
           else round(ppombts.taked_first_tower_sum::numeric / ppombts.processed, 2) end  as taked_first_tower_rate,
       case
           when ppombts.snitched_aegis_sum is null then 0
           else ppombts.snitched_aegis_sum end                                            as snitched_aegis_sum,
       case
           when ppombts.processed is null or ppombts.processed = 0 then 0
           when ppombts.snitched_aegis_sum is null then 0
           else round(ppombts.snitched_aegis_sum::numeric / ppombts.processed, 2) end     as snitched_aegis_rate
FROM main_pro_team_stat mpts
         LEFT JOIN radiant_pro_team_stat rpts on mpts.id = rpts.team_id
         LEFT JOIN dire_pro_team_stat dpts on mpts.id = dpts.team_id
         LEFT JOIN pro_player_off_match_by_team_stat ppombts on mpts.id = ppombts.team_id;