package com.analytics.dota.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProTeamStatisticResponseDto {

    @Schema(description = "Идентификатор про команды")
    private String proTeamId;
    @Schema(description = "Название про команды")
    private String name;
    @Schema(description = "Тэг про команды")
    private String tag;
    @Schema(description = "Url логотипа про команды")
    private String logoUrl;
    @Schema(description = "Идентификатор файла с изображением логотипа про команды")
    private String imageId;
    @Schema(description = "Рейтинг про команды")
    private Double rating;
    @Schema(description = "Общий процент побед команды")
    private Double allWinRate;
    @Schema(description = "Общее количество выйгранных матчей")
    private Integer allWin;
    @Schema(description = "Общее количество проигранных матчей")
    private Integer allLosses;
    @Schema(description = "Количество матчей, на основе которых подсчитана статистика")
    private Integer processedMatches;
    @Schema(description = "Количество сыгранных матчей за сторону света")
    private Integer radiantMatchCount;
    @Schema(description = "Количество сыгранных матчей за сторону тьмы")
    private Integer direMatchCount;
    @Schema(description = "Количество выйгранных матчей за сторону света")
    private Integer radiantWinCount;
    @Schema(description = "Количество выйгранных матчей за сторону тьмы")
    private Integer direWinCount;
    @Schema(description = "Процент побед за сторону света")
    private Double currentRadiantWinRate;
    @Schema(description = "Процент побед за сторону тьмы")
    private Double currentDireWinRate;
    @Schema(description = "Процент побед на основе обработанных матчей")
    private Double currentWinRate;
    @Schema(description = "Среднее время совершения первого убийства за сторону света")
    private LocalTime avgRadiantFirstBloodTime;
    @Schema(description = "Среднее время совершения первого убийства за сторону тьмы")
    private LocalTime avgDireFirstBloodTime;
    @Schema(description = "Общее среднее время совершения первого убийства")
    private LocalTime avgFirstBloodTime;
    @Schema(description = "Средняя продолжительность матча за сторону света")
    private LocalTime avgRadiantDuration;
    @Schema(description = "Средняя продолжительность матча за сторону тьмы")
    private LocalTime avgDireDuration;
    @Schema(description = "Общая средняя продолжительность матча")
    private LocalTime avgDuration;
    @Schema(description = "Среднее количество нажатий в минуту")
    private Double avgApm;
    @Schema(description = "Средний достигаемый уровень героя игроками")
    private Double avgLevel;
    @Schema(description = "Общее количество выкупов")
    private Integer sumBuybackCount;
    @Schema(description = "Среднее количество выкупов за матч")
    private Double avgBuybackCount;
    @Schema(description = "Среднее количество убийств вражеских героев за матч")
    private Double avgKills;
    @Schema(description = "Количество убийств вражеских героев в минуту")
    private Double killsPerMinute;
    @Schema(description = "Среднее количество смертей за матч")
    private Double avgDeath;
    @Schema(description = "Количество смертей в минуту")
    private Double deathsPerMinute;
    @Schema(description = "Среднее количество помощи за матч")
    private Double avgAssists;
    @Schema(description = "Средний показатель KDA за матч")
    private Double avgKda;
    @Schema(description = "Среднее количество добиваний вражеских крипов за матч")
    private Double avgLastHits;
    @Schema(description = "Среднее количество добиваний дружественных крипов за матч")
    private Double avgDenies;
    @Schema(description = "Общее количество стакнутых лагерей")
    private Integer sumCampsStacked;
    @Schema(description = "Среднее количество стакнутых лагерей за матч")
    private Double avgCampsStacked;
    @Schema(description = "Общее количество стакнутых крипов")
    private Integer sumCreepsStacked;
    @Schema(description = "Среднее количество стакнутых крипов за матч")
    private Double avgCreepsStacked;
    @Schema(description = "Среднее количество времени оглушения вражеских героев за матч")
    private Double avgStunDuration;
    @Schema(description = "Среднее количество заработанного опыта за матче")
    private Double avgTotalXp;
    @Schema(description = "Среднее количество получаемого опыта в минуту в матче")
    private Double avgXpm;
    @Schema(description = "Средняя общая ценность героев в матче")
    private Double avgNetWorth;
    @Schema(description = "Среднее количество получаемого золота в матче")
    private Double avgGpm;
    @Schema(description = "Среднее количество наносимого урона вражеским героям в матче")
    private Double avgHeroDamage;
    @Schema(description = "Среднее количество исцеляемого здоровья союзным героям в матче")
    private Double avgHeroHealing;
    @Schema(description = "Среднее количество наносимого урона вражеским вышкам в матче")
    private Double avgTowerDamage;
    @Schema(description = "Общее количество подобранных рун")
    private Integer sumRunePickups;
    @Schema(description = "Среднее количество подбираемых рун в матче")
    private Double avgRunePickups;
    @Schema(description = "Общее количество установленных observer вардов")
    private Integer sumObserverPlaced;
    @Schema(description = "Среднее количество устанавливаемых observer вардов в матче")
    private Double avgObserverPlaced;
    @Schema(description = "Общее количество установленных sentry вардов")
    private Integer sumSentryPlaced;
    @Schema(description = "Среднее количество устанавливаемых sentry вардов в матче")
    private Double avgSentryPlaced;
    @Schema(description = "Общее количество убиваемых крипов на линии")
    private Integer sumLaneKills;
    @Schema(description = "Среднее количество убиваемых крипов на линии в матче")
    private Double avgLaneKills;
    @Schema(description = "Общее количество убиваемых нейтральны крипов")
    private Integer sumNeutralKills;
    @Schema(description = "Среднее количество убиваемых нейтральны крипов в матче")
    private Double avgNeutralKills;
    @Schema(description = "Общее количество убиваемых древних крипов")
    private Integer sumAncientKills;
    @Schema(description = "Среднее количество убиваемых древних крипов в матче")
    private Double avgAncientKills;
    @Schema(description = "Общее количество убиваемых рошанов")
    private Integer sumRoshanKills;
    @Schema(description = "Среднее количество убиваемых рошанов в матче")
    private Double avgRoshanKills;
    @Schema(description = "Общее количество убиваемых курьеров")
    private Integer sumCourierKills;
    @Schema(description = "Среднее количество убиваемых курьеров в матче")
    private Double avgCourierKills;
    @Schema(description = "Общее количество убиваемых observer вардов")
    private Integer sumObserverKills;
    @Schema(description = "Среднее количество убиваемых observer вардов в матче")
    private Double avgObserverKills;
    @Schema(description = "Общее количество убиваемых sentry вардов")
    private Integer sumSentryKills;
    @Schema(description = "Среднее количество убиваемых sentry вардов в матче")
    private Double avgSentryKills;
    @Schema(description = "Общее количество убиваемых вражеских башен")
    private Integer sumTowerKills;
    @Schema(description = "Среднее количество убиваемых вражеских башен в матче")
    private Double avgTowerKills;
    @Schema(description = "Общее количество убиваемых вражеских бараков")
    private Integer sumBarackKills;
    @Schema(description = "Среднее количество убиваемых вражеских бараков в матче")
    private Double avgBarackKills;
    @Schema(description = "Общее количество совершенных первых убийств вражеского героя в матче")
    private Integer sumTakedFirstBlood;
    @Schema(description = "Частота совершения первого убийства вражеского героя в матче")
    private Double takedFirstBloodRate;
    @Schema(description = "Общее количество совершенных первых убийств рошана в матче")
    private Integer sumTakedFirstRoshan;
    @Schema(description = "Частота совершения первого убийства рошана в матче")
    private Double takedFirstRoshanRate;
    @Schema(description = "Общее количество совершенных первых убийств вражеской вышки в матче")
    private Integer sumTakedFirstTower;
    @Schema(description = "Частота совершения первого убийства вражеской вышки в матче")
    private Double takedFirstTowerRate;
    @Schema(description = "Общее количество украденных aegis'ов в матче")
    private Integer sumSnitchedAegis;
    @Schema(description = "Частота кражи aegis в матче")
    private Double snitchedAegisRate;
}
