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
@Table(name = "hero")
@Getter
@Setter
public class Hero {
    @Id
    @Column(name = "id")
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    private String id;
    @Column(name = "name")
    private String name;
    @Column(name = "hero_id")
    private Integer heroId;
    @Column(name = "image_url")
    private String imageUrl;
    @Column(name = "icon_url")
    private String iconUrl;
    @Column(name = "image_id")
    private String imageId;
    @Column(name = "create_date")
    private LocalDateTime createDate;
    @Column(name = "modif_date")
    private LocalDateTime modifDate;
}
