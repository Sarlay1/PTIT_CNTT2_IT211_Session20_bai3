package com.example.session20_bai3.repository;

import com.example.session20_bai3.entity.AppUser;
import com.example.session20_bai3.entity.UserToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserTokenRepository
        extends JpaRepository<UserToken, Long> {

    List<UserToken> findByUser(AppUser user);

    Optional<UserToken> findByRefreshToken(String token);
}