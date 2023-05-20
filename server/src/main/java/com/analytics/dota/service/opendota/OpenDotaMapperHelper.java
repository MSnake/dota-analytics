package com.analytics.dota.service.opendota;

import com.analytics.dota.db.model.Hero;
import com.analytics.dota.db.model.ProPlayer;
import com.analytics.dota.db.model.ProPlayerOfficialMatch;
import com.analytics.dota.db.model.ProTeam;
import com.analytics.dota.mapper.ModelMapper;
import com.analytics.dota.model.opendota.ProTeamRosterPlayerInfo;
import com.analytics.dota.model.opendota.TeamInfo;
import com.analytics.dota.model.opendota.matches.MatchInfo;
import com.analytics.dota.model.opendota.matches.MatchObjectiveInfo;
import com.analytics.dota.model.opendota.matches.MatchObjectiveKeyEnum;
import com.analytics.dota.model.opendota.matches.MatchObjectiveTypeEnum;
import com.analytics.dota.model.opendota.matches.MatchPlayerInfo;
import com.analytics.dota.model.opendota.matches.MatchPlayerPurchaseKeyEnum;
import com.analytics.dota.model.opendota.playerInfo.PlayerInfo;
import com.analytics.dota.model.opendota.playerInfo.PlayerProfileInfo;
import com.analytics.dota.service.HeroService;
import com.analytics.dota.service.ProPlayerService;
import com.analytics.dota.service.ProTeamService;
import com.analytics.dota.utils.exceptions.OpenDotaEmptyResponseException;
import io.micrometer.common.util.StringUtils;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class OpenDotaMapperHelper {

    private final static String DEFAULT_PLAYER_NAME = "Unknown";
    private final static Integer RADIANT_TEAM_NUMBER = 2;
    private final static Integer DIRE_TEAM_NUMBER = 3;

    private final ProPlayerService proPlayerService;
    private final ProTeamService proTeamService;
    private final HeroService heroService;
    private final OpenDotaClientService openDotaClientService;

    protected final ModelMapper mapper;

    public ProPlayer getProPlayerData(@NotNull Long accountId) {
        try {
            Optional<ProPlayer> foundedPlayer = proPlayerService.findByAccountId(accountId);
            if (foundedPlayer.isEmpty()) {
                PlayerInfo playerInfo = openDotaClientService.getPlayerInfo(accountId);
                return createProPlayerData(playerInfo);
            }
            return foundedPlayer.get();
        } catch (OpenDotaEmptyResponseException ex) {
            log.error("OpenDotaMapperHelper::getProPlayerData can't get player data. Details: {}", ex.getMessage());
            return null;
        }
    }

    public ProTeam getProTeamData(@NotNull Integer teamId) {
        try {
            Optional<ProTeam> founded = proTeamService.findByTeamId(teamId);
            if (founded.isEmpty()) {
                TeamInfo teamInfo = openDotaClientService.getTeamInfo(teamId);
                ProTeam proTeam = mapper.teamInfoToProTeam(teamInfo);
                return proTeamService.create(proTeam);
            }
            return founded.get();
        } catch (OpenDotaEmptyResponseException ex) {
            log.error("OpenDotaMapperHelper::getProTeamData can't get team data. Details: {}", ex.getMessage());
            return null;
        }
    }

    public ProPlayer createProPlayerData(PlayerInfo playerInfo) {
        ProPlayer proPlayer = mapPlayerInfoToProPlayer(playerInfo);
        Optional<ProPlayer> founded = proPlayerService.findByAccountId(proPlayer.getAccountId());
        if (founded.isPresent()) {
            proPlayer.setId(founded.get().getId());
            return proPlayerService.update(proPlayer);
        } else {
            return proPlayerService.create(proPlayer);
        }
    }

    private ProPlayer mapPlayerInfoToProPlayer(PlayerInfo playerInfo) {
        ProPlayer result = new ProPlayer();
        result.setSteamId(playerInfo.getProfile().getSteamId());
        result.setAccountId(playerInfo.getProfile().getAccountId());
        String name = StringUtils.isNotEmpty(playerInfo.getProfile().getName()) ? playerInfo.getProfile().getName() : playerInfo.getProfile().getPersonaName();
        if (StringUtils.isEmpty(name)) {
            log.error("OpenDotaMapperHelper:mapPlayerInfoToProPlayer empty player name for account id {}", playerInfo.getProfile().getAccountId());
            name = DEFAULT_PLAYER_NAME;
        }
        result.setName(name);
        result.setCountryCode(playerInfo.getProfile().getLocCountryCode());
        result.setPhotoUrl(playerInfo.getProfile().getAvatarFull());
        result.setSteamUrl(playerInfo.getProfile().getProfileurl());
        return result;
    }

    public ProPlayer processProTeamRosterPlayerInfo(ProTeamRosterPlayerInfo proTeamRosterPlayerInfo) {
        PlayerInfo playerInfo = openDotaClientService.getPlayerInfo(proTeamRosterPlayerInfo.getAccountId());
        if (Objects.isNull(playerInfo.getProfile())) {
            log.error("OpenDotaMapperHelper:processProTeamRosterPlayerInfo empty player profile with account id {}",
                    proTeamRosterPlayerInfo.getAccountId());
            playerInfo.setProfile(new PlayerProfileInfo());
        }
        if (Objects.isNull(playerInfo.getProfile().getAccountId())) {
            log.error("OpenDotaMapperHelper:processProTeamRosterPlayerInfo empty player account id in profile when get player info by account id {}", proTeamRosterPlayerInfo.getAccountId());
            playerInfo.getProfile().setAccountId(proTeamRosterPlayerInfo.getAccountId());
        }
        return createProPlayerData(playerInfo);
    }

    public Optional<ProPlayerOfficialMatch> mapMatchPlayerInfoToProPlayerOfficialMatch(MatchPlayerInfo matchPlayerInfo, List<MatchObjectiveInfo> objectivesInfo) {
        if (Objects.isNull(matchPlayerInfo.getMatchId())) {
            log.error("OpenDotaMapperHelper:mapMatchPlayerInfoToProPlayerOfficialMatch can't define match id");
            return Optional.empty();
        }

        if (Objects.isNull(matchPlayerInfo.getAccountId())) {
            log.error("OpenDotaMapperHelper:mapMatchPlayerInfoToProPlayerOfficialMatch can't define player account id in match id {}",
                    matchPlayerInfo.getMatchId());
            return Optional.empty();
        }
        ProPlayer proPlayerData = getProPlayerData(matchPlayerInfo.getAccountId());
        if (Objects.isNull(proPlayerData)) {
            log.error("OpenDotaMapperHelper:mapMatchPlayerInfoToProPlayerOfficialMatch can't define player data for player account id {}",
                    matchPlayerInfo.getAccountId());
            return Optional.empty();
        }
        if (Objects.isNull(matchPlayerInfo.getHeroId())) {
            log.error("OpenDotaMapperHelper:mapMatchPlayerInfoToProPlayerOfficialMatch can't define hero id in match id {} for account id {}",
                    matchPlayerInfo.getMatchId(), matchPlayerInfo.getAccountId());
            return Optional.empty();
        }
        Hero foundedHero = heroService.findByHeroId(matchPlayerInfo.getHeroId()).orElse(null);
        if (Objects.isNull(foundedHero)) {
            log.error("OpenDotaMapperHelper:mapMatchPlayerInfoToProPlayerOfficialMatch can't find hero by id {} in match id {} for account id {}",
                    matchPlayerInfo.getHeroId(), matchPlayerInfo.getMatchId(), matchPlayerInfo.getAccountId());
            return Optional.empty();
        }

        if (Objects.isNull(matchPlayerInfo.getPlayerSlot())) {
            log.error("OpenDotaMapperHelper:mapMatchPlayerInfoToProPlayerOfficialMatch player slot is empty in match id {} for account id {}",
                    matchPlayerInfo.getMatchId(), matchPlayerInfo.getAccountId());
        }

        if (Objects.isNull(matchPlayerInfo.getPurchase())) {
            log.error("OpenDotaMapperHelper:mapMatchPlayerInfoToProPlayerOfficialMatch purchase is empty in match id {} for account id {}",
                    matchPlayerInfo.getMatchId(), matchPlayerInfo.getAccountId());
            matchPlayerInfo.setPurchase(new HashMap<>());
        }

        if (Objects.isNull(objectivesInfo) || objectivesInfo.isEmpty()) {
            log.error("OpenDotaMapperHelper:mapMatchPlayerInfoToProPlayerOfficialMatch objectives is empty in match id {}",
                    matchPlayerInfo.getMatchId());
            objectivesInfo = new ArrayList<>();
        }

        ProPlayerOfficialMatch result = mapper.matchPlayerInfoToProPlayerOfficialMatch(matchPlayerInfo);
        result.setProPlayerId(proPlayerData.getId());
        result.setHeroId(foundedHero.getId());

        // SET TAKE FB
        result.setTakedFirstBlood(false);
        Optional<MatchObjectiveInfo> firstBloodObjFounded = objectivesInfo.stream()
                .filter(data -> MatchObjectiveTypeEnum.get(data.getType()) == MatchObjectiveTypeEnum.FIRSTBLOOD).findAny();
        if (firstBloodObjFounded.isPresent()) {
            MatchObjectiveInfo fbInfo = firstBloodObjFounded.get();
            if (Objects.nonNull(fbInfo.getPlayerSlot()) && Objects.nonNull(matchPlayerInfo.getPlayerSlot()) &&
                    matchPlayerInfo.getPlayerSlot().intValue() == fbInfo.getPlayerSlot().intValue()) {
                result.setTakedFirstBlood(true);
            }
        }

        // SET TAKE FIRST TOWER
        result.setTakedFirstTower(false);
        Optional<MatchObjectiveInfo> firstTowerObjFounded = objectivesInfo.stream()
                .filter(data -> MatchObjectiveTypeEnum.get(data.getType()) == MatchObjectiveTypeEnum.BUILDING_KILL)
                .filter(data -> {
                    MatchObjectiveKeyEnum objKey = MatchObjectiveKeyEnum.get(String.valueOf(data.getKey()));
                    return objKey == MatchObjectiveKeyEnum.DIRE_T1_BOT || objKey == MatchObjectiveKeyEnum.DIRE_T1_MID ||
                            objKey == MatchObjectiveKeyEnum.DIRE_T1_TOP || objKey == MatchObjectiveKeyEnum.RADIANT_T1_TOP ||
                            objKey == MatchObjectiveKeyEnum.RADIANT_T1_BOT || objKey == MatchObjectiveKeyEnum.RADIANT_T1_MID;
                }).min(Comparator.comparing(MatchObjectiveInfo::getTime));
        if (firstTowerObjFounded.isPresent()) {
            MatchObjectiveInfo fbInfo = firstTowerObjFounded.get();
            if (Objects.nonNull(fbInfo.getPlayerSlot()) && Objects.nonNull(matchPlayerInfo.getPlayerSlot()) &&
                    matchPlayerInfo.getPlayerSlot().intValue() == fbInfo.getPlayerSlot().intValue()) {
                result.setTakedFirstTower(true);
            }
        }

        // SET COUNT DESTROYED BARACKS
        if (Objects.nonNull(matchPlayerInfo.getPlayerSlot()) && (Objects.isNull(result.getBarackKills()) || result.getBarackKills().intValue() == 0)) {
            long countFounded = objectivesInfo.stream()
                    .filter(data -> MatchObjectiveTypeEnum.get(data.getType()) == MatchObjectiveTypeEnum.BUILDING_KILL &&
                            Objects.nonNull(data.getPlayerSlot()))
                    .filter(data -> {
                        MatchObjectiveKeyEnum objKey = MatchObjectiveKeyEnum.get(String.valueOf(data.getKey()));
                        return matchPlayerInfo.getPlayerSlot().intValue() == data.getPlayerSlot() &&
                                (objKey == MatchObjectiveKeyEnum.DIRE_MELEE_RAX_BOT || objKey == MatchObjectiveKeyEnum.DIRE_MELEE_RAX_TOP ||
                                        objKey == MatchObjectiveKeyEnum.DIRE_MELEE_RAX_MID || objKey == MatchObjectiveKeyEnum.DIRE_RANGE_RAX_MID ||
                                        objKey == MatchObjectiveKeyEnum.DIRE_RANGE_RAX_BOT || objKey == MatchObjectiveKeyEnum.DIRE_RANGE_RAX_TOP ||
                                        objKey == MatchObjectiveKeyEnum.RADIANT_MELEE_RAX_BOT || objKey == MatchObjectiveKeyEnum.RADIANT_MELEE_RAX_TOP ||
                                        objKey == MatchObjectiveKeyEnum.RADIANT_MELEE_RAX_MID || objKey == MatchObjectiveKeyEnum.RADIANT_RANGE_RAX_MID ||
                                        objKey == MatchObjectiveKeyEnum.RADIANT_RANGE_RAX_BOT || objKey == MatchObjectiveKeyEnum.RADIANT_RANGE_RAX_TOP);
                    }).count();
            result.setBarackKills((short) countFounded);
        }

        // SET SNITCHED AEGIS and TAKE FIRST ROSHAN
        result.setSnitchedAegis(false);
        result.setTakedFirstRoshan(false);
        if (Objects.nonNull(matchPlayerInfo.getPlayerSlot())) {
            int teamNumber = matchPlayerInfo.getPlayerSlot().intValue() > 4 ? RADIANT_TEAM_NUMBER : DIRE_TEAM_NUMBER;
            List<MatchObjectiveInfo> killedRoshans = objectivesInfo.stream()
                    .filter(data -> MatchObjectiveTypeEnum.get(data.getType()) == MatchObjectiveTypeEnum.ROSHAN_KILL)
                    .sorted(Comparator.comparing(MatchObjectiveInfo::getTime)).collect(Collectors.toList());
            List<MatchObjectiveInfo> pickUpAegis = objectivesInfo.stream()
                    .filter(data -> MatchObjectiveTypeEnum.get(data.getType()) == MatchObjectiveTypeEnum.GET_AEGIS)
                    .sorted(Comparator.comparing(MatchObjectiveInfo::getTime)).collect(Collectors.toList());
            Optional<MatchObjectiveInfo> killedRoshansFirstFound = killedRoshans.stream().findFirst();
            if (killedRoshansFirstFound.isPresent()) {
                MatchObjectiveInfo killedFirstRoshanInfo = killedRoshansFirstFound.get();
                if (Objects.nonNull(killedFirstRoshanInfo.getTeam()) && teamNumber == killedFirstRoshanInfo.getTeam().intValue()) {
                    result.setTakedFirstRoshan(true);
                }
            }
            for (int i = 0; i < killedRoshans.size(); i++) {
                MatchObjectiveInfo killedRoshanInfo = killedRoshans.get(i);
                if (pickUpAegis.size() < i) {
                    MatchObjectiveInfo getAegisInfo = pickUpAegis.get(i);
                    if (Objects.nonNull(killedRoshanInfo.getTeam()) && teamNumber != killedRoshanInfo.getTeam().intValue() &&
                            Objects.nonNull(getAegisInfo.getPlayerSlot()) && getAegisInfo.getPlayerSlot().intValue() == matchPlayerInfo.getPlayerSlot()) {
                        result.setSnitchedAegis(true);
                    }
                }
            }
        }

        if (Objects.isNull(result.getPurchaseTpscroll()) || result.getPurchaseTpscroll().intValue() == 0) {
            Integer value = matchPlayerInfo.getPurchase().get(MatchPlayerPurchaseKeyEnum.TP.getPurchaseItemName());
            if (Objects.nonNull(value)) {
                result.setPurchaseTpscroll(value.shortValue());
            }
        }
        if (Objects.isNull(result.getPurchaseWardObserver()) || result.getPurchaseWardObserver().intValue() == 0) {
            Integer value = matchPlayerInfo.getPurchase().get(MatchPlayerPurchaseKeyEnum.OBSERVER_WARD.getPurchaseItemName());
            if (Objects.nonNull(value)) {
                result.setPurchaseWardObserver(value.shortValue());
            }
        }

        if (Objects.isNull(result.getPurchaseWardSentry()) || result.getPurchaseWardSentry().intValue() == 0) {
            Integer value = matchPlayerInfo.getPurchase().get(MatchPlayerPurchaseKeyEnum.SENTRY_WARD.getPurchaseItemName());
            if (Objects.nonNull(value)) {
                result.setPurchaseWardSentry(value.shortValue());
            }
        }

        //TODO как искать?
        //result.setTakedFirstRoshan(false);
        return Optional.ofNullable(result);

    }

//    public ProPlayerOfficialMatch processMatchInfoToProPlayerOfficialMatch(MatchInfo matchInfo) {
//        matchInfo.getPlayers().forEach(data -> {
//            ProPlayerOfficialMatch proPlayerOfficialMatch = mapMatchPlayerInfoToProPlayerOfficialMatch(data).orElse(null);
//            if (Objects.nonNull(proPlayerOfficialMatch)) {
//                proPlayerOfficialMatch.setProTeamOfficialMatchId(createdOfficialMatch.getId());
//                Optional<ProPlayerOfficialMatch> foundedMatchInfo = proPlayerOfficialMatchService.findByMatchIdAndProPlayerId(proPlayerOfficialMatch.getMatchId(), proPlayerOfficialMatch.getProPlayerId());
//                if (foundedMatchInfo.isEmpty()) {
//                    proPlayerOfficialMatchService.create(proPlayerOfficialMatch);
//                }
//            }
//        });
//    }
}
