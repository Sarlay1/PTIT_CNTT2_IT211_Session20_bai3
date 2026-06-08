package com.example.session20_bai3.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "user_tokens")
@Data
public class UserToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String refreshToken;

    private Boolean isRevoked;

    private Boolean isExpired;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private AppUser user;
}