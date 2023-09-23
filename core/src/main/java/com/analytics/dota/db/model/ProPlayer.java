package com.analytics.dota.db.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;

@Entity
@Table(name = "pro_player")
@Getter
@Setter
public class ProPlayer {
    @Id
    @Column(name = "id")
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    private String id;
    @Column(name = "name")
    private String name;
    @Column(name = "account_id")
    private Long accountId;
    @Column(name = "steam_id")
    private Long steamId;
    @Column(name = "steam_url")
    private String steamUrl;
    @Column(name = "photo_url")
    private String photoUrl;
    @Column(name = "image_id")
    private String imageId;
    @Column(name = "country_code")
    private String countryCode;
    @Column(name = "create_date")
    private LocalDateTime createDate;
    @Column(name = "modif_date")
    private LocalDateTime modifDate;
}
