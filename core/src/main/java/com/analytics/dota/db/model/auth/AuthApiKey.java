package com.analytics.dota.db.model.auth;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "auth_api_key")
@Getter
@Setter
public class AuthApiKey {
    @Id
    @Column(name = "id")
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    private String id;
    @Column(name = "name")
    private String name;
    @Column(name = "description")
    private String description;
    @Column(name = "email")
    private String email;
    @Column(name = "expire_date")
    private LocalDate expireDate;
    @Column(name = "create_date")
    private LocalDateTime createDate;
    @Column(name = "modif_date")
    private LocalDateTime modifDate;
}
