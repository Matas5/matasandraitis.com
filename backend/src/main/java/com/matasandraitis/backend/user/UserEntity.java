package com.matasandraitis.backend.user;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

@Entity
@Table(name="USERS")
public class UserEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private String username;
    private Integer age; // darom @Transient, jei norim, kad nepersistintu i DB kintamojo (per runtime suskaiciuojam patys)
}
