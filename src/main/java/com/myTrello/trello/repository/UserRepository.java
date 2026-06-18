package com.myTrello.trello.repository;

import com.myTrello.trello.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findByUserId(Long UserId);
}
