package com.myTrello.trello.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class User {

    @Id
    private Long userId;

    private String email;

    private String password;
}
